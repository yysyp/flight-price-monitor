package com.example.demo.scheduler;

import com.example.demo.service.MessageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Message scheduler for processing pending messages
 */
@Component
public class MessageScheduler {

    private static final Logger logger = LoggerFactory.getLogger(MessageScheduler.class);

    @Autowired
    private MessageService messageService;

    /**
     * Process pending messages every 5 seconds
     */
    @Scheduled(fixedRate = 5000, initialDelay = 5000)
    public void processPendingMessages() {
        try {
            logger.info("Starting to process pending messages");
            messageService.processPendingMessages();
        } catch (Exception e) {
            logger.error("Error in message scheduler", e);
        }
    }
}
