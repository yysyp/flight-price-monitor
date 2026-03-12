package com.example.demo.service;

import com.example.demo.dto.MessageRequest;
import com.example.demo.entity.Message;
import com.example.demo.entity.MessageLog;
import com.example.demo.repository.MessageLogRepository;
import com.example.demo.repository.MessageRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Message service unit tests
 */
@ExtendWith(MockitoExtension.class)
class MessageServiceTest {

    @Mock
    private MessageRepository messageRepository;

    @Mock
    private MessageLogRepository messageLogRepository;

    @InjectMocks
    private MessageService messageService;

    private Message testMessage;
    private MessageRequest testRequest;

    @BeforeEach
    void setUp() {
        testMessage = new Message();
        testMessage.setId(1L);
        testMessage.setTopic("test.topic");
        testMessage.setPayload("test payload");
        testMessage.setStatus(Message.MessageStatus.PENDING);
        testMessage.setRetryCount(0);
        testMessage.setMaxRetries(3);
        testMessage.setCreatedAt(Instant.now());
        testMessage.setUpdatedAt(Instant.now());

        testRequest = new MessageRequest();
        testRequest.setTopic("test.topic");
        testRequest.setPayload("test payload");
        testRequest.setHeaders("test-headers");
        testRequest.setMaxRetries(3);
    }

    @Test
    void testCreateMessage_Success() {
        // Given
        when(messageRepository.save(any(Message.class))).thenReturn(testMessage);

        // When
        var response = messageService.createMessage(testRequest, "test-user");

        // Then
        assertNotNull(response);
        assertEquals("test.topic", response.getTopic());
        assertEquals("test payload", response.getPayload());
        assertEquals(Message.MessageStatus.PENDING, response.getStatus());
        verify(messageRepository, times(1)).save(any(Message.class));
    }

    @Test
    void testGetMessageById_Success() {
        // Given
        when(messageRepository.findById(1L)).thenReturn(Optional.of(testMessage));

        // When
        var response = messageService.getMessageById(1L);

        // Then
        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("test.topic", response.getTopic());
        verify(messageRepository, times(1)).findById(1L);
    }

    @Test
    void testGetMessageById_NotFound() {
        // Given
        when(messageRepository.findById(1L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(com.example.demo.exception.BusinessException.class,
                () -> messageService.getMessageById(1L));
        verify(messageRepository, times(1)).findById(1L);
    }

    @Test
    void testGetAllMessages_Success() {
        // Given
        when(messageRepository.findAll()).thenReturn(Arrays.asList(testMessage));

        // When
        var responses = messageService.getAllMessages();

        // Then
        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals("test.topic", responses.get(0).getTopic());
        verify(messageRepository, times(1)).findAll();
    }

    @Test
    void testGetMessagesByTopic_Success() {
        // Given
        when(messageRepository.findByTopic("test.topic")).thenReturn(Arrays.asList(testMessage));

        // When
        var responses = messageService.getMessagesByTopic("test.topic");

        // Then
        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals("test.topic", responses.get(0).getTopic());
        verify(messageRepository, times(1)).findByTopic("test.topic");
    }

    @Test
    void testGetMessagesByStatus_Success() {
        // Given
        when(messageRepository.findByStatus(Message.MessageStatus.PENDING))
                .thenReturn(Arrays.asList(testMessage));

        // When
        var responses = messageService.getMessagesByStatus(Message.MessageStatus.PENDING);

        // Then
        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(Message.MessageStatus.PENDING, responses.get(0).getStatus());
        verify(messageRepository, times(1)).findByStatus(Message.MessageStatus.PENDING);
    }

    @Test
    void testDeleteMessage_Success() {
        // Given
        when(messageRepository.findById(1L)).thenReturn(Optional.of(testMessage));
        doNothing().when(messageRepository).deleteById(1L);

        // When
        messageService.deleteMessage(1L, "test-user");

        // Then
        verify(messageRepository, times(1)).findById(1L);
        verify(messageRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteMessage_NotFound() {
        // Given
        when(messageRepository.findById(1L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(com.example.demo.exception.BusinessException.class,
                () -> messageService.deleteMessage(1L, "test-user"));
        verify(messageRepository, times(1)).findById(1L);
        verify(messageRepository, never()).deleteById(anyLong());
    }

    @Test
    void testProcessMessage_Success() {
        // Given
        when(messageRepository.findById(1L)).thenReturn(Optional.of(testMessage));
        when(messageRepository.save(any(Message.class))).thenReturn(testMessage);
        when(messageLogRepository.save(any(MessageLog.class))).thenReturn(new MessageLog());

        // When
        messageService.processMessage(1L);

        // Then
        assertEquals(Message.MessageStatus.COMPLETED, testMessage.getStatus());
        verify(messageRepository, atLeast(2)).save(any(Message.class));
        verify(messageLogRepository, atLeast(2)).save(any(MessageLog.class));
    }

    @Test
    void testProcessMessage_WithRetry() {
        // Given
        testMessage.setPayload("test fail");
        when(messageRepository.findById(1L)).thenReturn(Optional.of(testMessage));
        when(messageRepository.save(any(Message.class))).thenReturn(testMessage);
        when(messageLogRepository.save(any(MessageLog.class))).thenReturn(new MessageLog());

        // When
        messageService.processMessage(1L);

        // Then
        assertEquals(Message.MessageStatus.RETRY, testMessage.getStatus());
        assertEquals(1, testMessage.getRetryCount());
        verify(messageRepository, atLeast(2)).save(any(Message.class));
        verify(messageLogRepository, atLeast(2)).save(any(MessageLog.class));
    }

    @Test
    void testProcessMessage_MaxRetriesExceeded() {
        // Given
        testMessage.setPayload("test fail");
        testMessage.setRetryCount(3);
        testMessage.setMaxRetries(3);
        when(messageRepository.findById(1L)).thenReturn(Optional.of(testMessage));
        when(messageRepository.save(any(Message.class))).thenReturn(testMessage);
        when(messageLogRepository.save(any(MessageLog.class))).thenReturn(new MessageLog());

        // When
        messageService.processMessage(1L);

        // Then
        assertEquals(Message.MessageStatus.FAILED, testMessage.getStatus());
        assertEquals(3, testMessage.getRetryCount());
        verify(messageRepository, atLeast(2)).save(any(Message.class));
        verify(messageLogRepository, atLeast(2)).save(any(MessageLog.class));
    }

    @Test
    void testProcessPendingMessages_Success() {
        // Given
        when(messageRepository.findPendingMessages(any(Instant.class)))
                .thenReturn(Arrays.asList(testMessage));
        when(messageRepository.findRetryMessages(any(Instant.class)))
                .thenReturn(List.of());
        when(messageRepository.findById(1L)).thenReturn(Optional.of(testMessage));
        when(messageRepository.save(any(Message.class))).thenReturn(testMessage);
        when(messageLogRepository.save(any(MessageLog.class))).thenReturn(new MessageLog());

        // When
        messageService.processPendingMessages();

        // Then
        verify(messageRepository, times(1)).findPendingMessages(any(Instant.class));
        verify(messageRepository, times(1)).findRetryMessages(any(Instant.class));
    }
}
