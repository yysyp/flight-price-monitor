package com.example.demo.dto;

import com.example.demo.entity.Message;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Message response DTO
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageResponse {

    private Long id;
    private String topic;
    private String payload;
    private Message.MessageStatus status;
    private String headers;
    private Integer retryCount;
    private Integer maxRetries;
    private Instant scheduledAt;
    private Instant createdAt;
    private Instant updatedAt;

    /**
     * Convert from Entity to DTO
     */
    public static MessageResponse fromEntity(Message message) {
        MessageResponse response = new MessageResponse();
        response.setId(message.getId());
        response.setTopic(message.getTopic());
        response.setPayload(message.getPayload());
        response.setStatus(message.getStatus());
        response.setHeaders(message.getHeaders());
        response.setRetryCount(message.getRetryCount());
        response.setMaxRetries(message.getMaxRetries());
        response.setScheduledAt(message.getScheduledAt());
        response.setCreatedAt(message.getCreatedAt());
        response.setUpdatedAt(message.getUpdatedAt());
        return response;
    }
}
