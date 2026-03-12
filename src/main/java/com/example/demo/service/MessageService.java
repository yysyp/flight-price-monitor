package com.example.demo.service;

import com.example.demo.dto.MessageRequest;
import com.example.demo.dto.MessageResponse;
import com.example.demo.entity.Message;
import com.example.demo.entity.MessageLog;
import com.example.demo.exception.BusinessException;
import com.example.demo.repository.MessageLogRepository;
import com.example.demo.repository.MessageRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Message service
 */
@Service
public class MessageService {

    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private MessageLogRepository messageLogRepository;

    /**
     * Create a new message
     */
    @Transactional
    public MessageResponse createMessage(MessageRequest request, String createdBy) {
        logger.info("Creating message for topic: {}", request.getTopic());

        Message message = new Message();
        message.setTopic(request.getTopic());
        message.setPayload(request.getPayload());
        message.setHeaders(request.getHeaders());
        message.setStatus(Message.MessageStatus.PENDING);
        message.setRetryCount(0);
        message.setMaxRetries(request.getMaxRetries() != null ? request.getMaxRetries() : 3);
        message.setCreatedAt(Instant.now());
        message.setCreatedBy(createdBy);
        message.setUpdatedAt(Instant.now());
        message.setUpdatedBy(createdBy);

        Message saved = messageRepository.save(message);
        logger.info("Message created with ID: {}", saved.getId());

        return MessageResponse.fromEntity(saved);
    }

    /**
     * Get message by ID
     */
    public MessageResponse getMessageById(Long id) {
        Optional<Message> message = messageRepository.findById(id);
        if (message.isEmpty()) {
            throw new BusinessException("404", "Message not found");
        }
        return MessageResponse.fromEntity(message.get());
    }

    /**
     * Get all messages
     */
    public List<MessageResponse> getAllMessages() {
        return messageRepository.findAll().stream()
                .map(MessageResponse::fromEntity)
                .toList();
    }

    /**
     * Get messages by topic
     */
    public List<MessageResponse> getMessagesByTopic(String topic) {
        return messageRepository.findByTopic(topic).stream()
                .map(MessageResponse::fromEntity)
                .toList();
    }

    /**
     * Get messages by status
     */
    public List<MessageResponse> getMessagesByStatus(Message.MessageStatus status) {
        return messageRepository.findByStatus(status).stream()
                .map(MessageResponse::fromEntity)
                .toList();
    }

    /**
     * Delete message
     */
    @Transactional
    public void deleteMessage(Long id, String deletedBy) {
        Optional<Message> message = messageRepository.findById(id);
        if (message.isEmpty()) {
            throw new BusinessException("404", "Message not found");
        }

        logger.info("Deleting message ID: {} by: {}", id, deletedBy);
        messageRepository.deleteById(id);
    }

    /**
     * Process a single message
     */
    @Transactional
    public void processMessage(Long messageId) {
        String traceId = UUID.randomUUID().toString();
        MDC.put("traceId", traceId);

        try {
            logger.info("Processing message ID: {}", messageId);

            Message message = messageRepository.findById(messageId)
                    .orElseThrow(() -> new BusinessException("404", "Message not found"));

            // Update status to processing
            message.setStatus(Message.MessageStatus.PROCESSING);
            message.setUpdatedAt(Instant.now());
            messageRepository.save(message);

            // Log processing start
            logMessageProcess(message, MessageLog.MessageStatus.PROCESSING, null, traceId);

            // Simulate message processing
            processMessageLogic(message);

            // Update status to completed
            message.setStatus(Message.MessageStatus.COMPLETED);
            message.setUpdatedAt(Instant.now());
            messageRepository.save(message);

            // Log processing completion
            logMessageProcess(message, MessageLog.MessageStatus.COMPLETED, null, traceId);

            logger.info("Message processed successfully: {}", messageId);

        } catch (Exception e) {
            logger.error("Error processing message ID: {}", messageId, e);

            Message message = messageRepository.findById(messageId).orElse(null);
            if (message != null) {
                // Check if we should retry
                if (message.getRetryCount() < message.getMaxRetries()) {
                    message.setStatus(Message.MessageStatus.RETRY);
                    message.setRetryCount(message.getRetryCount() + 1);
                    message.setUpdatedAt(Instant.now());
                    messageRepository.save(message);

                    logMessageProcess(message, MessageLog.MessageStatus.FAILED,
                            "Retry " + message.getRetryCount() + ": " + e.getMessage(), traceId);

                    logger.info("Message scheduled for retry: {} (attempt {}/{})",
                            messageId, message.getRetryCount(), message.getMaxRetries());
                } else {
                    message.setStatus(Message.MessageStatus.FAILED);
                    message.setUpdatedAt(Instant.now());
                    messageRepository.save(message);

                    logMessageProcess(message, MessageLog.MessageStatus.FAILED,
                            "Max retries exceeded: " + e.getMessage(), traceId);

                    logger.error("Message failed after max retries: {}", messageId);
                }
            }
        } finally {
            MDC.remove("traceId");
        }
    }

    /**
     * Process pending messages
     */
    @Transactional
    public void processPendingMessages() {
        Instant now = Instant.now();
        List<Message> pendingMessages = messageRepository.findPendingMessages(now);
        pendingMessages.addAll(messageRepository.findRetryMessages(now));

        logger.info("Found {} pending messages to process", pendingMessages.size());

        for (Message message : pendingMessages) {
            try {
                processMessage(message.getId());
            } catch (Exception e) {
                logger.error("Error processing message in batch: {}", message.getId(), e);
            }
        }
    }

    /**
     * Simulate message processing logic
     */
    private void processMessageLogic(Message message) {
        // In a real application, this would call the actual business logic
        logger.info("Processing message topic: {}, payload: {}",
                message.getTopic(), message.getPayload());

        // Simulate processing time
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new BusinessException("500", "Processing interrupted");
        }

        // Simulate occasional failure (10% chance)
        if (message.getPayload().contains("fail")) {
            throw new BusinessException("500", "Simulated processing failure");
        }
    }

    /**
     * Log message processing
     */
    private void logMessageProcess(Message message, MessageLog.MessageStatus status,
                                  String errorMessage, String traceId) {
        MessageLog log = new MessageLog();
        log.setMessageId(message.getId());
        log.setTopic(message.getTopic());
        log.setPayload(message.getPayload());
        log.setStatus(status);
        log.setErrorMessage(errorMessage);
        log.setProcessedAt(Instant.now());
        log.setCreatedAt(Instant.now());
        log.setCreatedBy(traceId);
        log.setUpdatedAt(Instant.now());
        log.setUpdatedBy(traceId);

        messageLogRepository.save(log);
    }
}
