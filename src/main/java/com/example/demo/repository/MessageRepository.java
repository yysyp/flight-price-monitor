package com.example.demo.repository;

import com.example.demo.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

/**
 * Message repository
 */
@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    /**
     * Find pending messages
     */
    @Query("SELECT m FROM Message m WHERE m.status = 'PENDING' AND (m.scheduledAt IS NULL OR m.scheduledAt <= :now) ORDER BY m.createdAt")
    List<Message> findPendingMessages(@Param("now") Instant now);

    /**
     * Find retry messages
     */
    @Query("SELECT m FROM Message m WHERE m.status = 'RETRY' AND m.retryCount < m.maxRetries AND (m.scheduledAt IS NULL OR m.scheduledAt <= :now) ORDER BY m.createdAt")
    List<Message> findRetryMessages(@Param("now") Instant now);

    /**
     * Find messages by status
     */
    List<Message> findByStatus(Message.MessageStatus status);

    /**
     * Find messages by topic
     */
    List<Message> findByTopic(String topic);
}
