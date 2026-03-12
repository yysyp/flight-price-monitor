package com.example.demo.repository;

import com.example.demo.entity.MessageLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

/**
 * Message log repository
 */
@Repository
public interface MessageLogRepository extends JpaRepository<MessageLog, Long> {

    /**
     * Find logs by message ID
     */
    List<MessageLog> findByMessageId(Long messageId);

    /**
     * Find logs by status
     */
    List<MessageLog> findByStatus(MessageLog.MessageStatus status);

    /**
     * Find logs by time range
     */
    List<MessageLog> findByProcessedAtBetween(Instant start, Instant end);
}
