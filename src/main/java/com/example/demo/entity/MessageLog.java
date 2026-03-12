package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * MessageLog Entity
 * Records message processing history
 */
@Entity
@Table(name = "message_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long messageId;

    @Column(length = 255)
    private String topic;

    @Column(columnDefinition = "TEXT")
    private String payload;

    @Enumerated(EnumType.STRING)
    private MessageStatus status;

    @Column(length = 1000)
    private String errorMessage;

    @Column(nullable = false)
    private Instant processedAt;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(length = 255)
    private String createdBy;

    @Column(nullable = false)
    private Instant updatedAt;

    @Column(length = 255)
    private String updatedBy;

    /**
     * Message status enum
     */
    public enum MessageStatus {
        PROCESSING,
        COMPLETED,
        FAILED
    }
}
