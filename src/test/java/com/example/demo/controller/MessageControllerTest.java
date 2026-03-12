package com.example.demo.controller;

import com.example.demo.dto.MessageRequest;
import com.example.demo.dto.MessageResponse;
import com.example.demo.entity.Message;
import com.example.demo.service.MessageService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Message controller unit tests
 */
@WebMvcTest(MessageController.class)
class MessageControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private MessageService messageService;

    private MessageResponse testResponse;
    private MessageRequest testRequest;

    @BeforeEach
    void setUp() {
        testResponse = new MessageResponse();
        testResponse.setId(1L);
        testResponse.setTopic("test.topic");
        testResponse.setPayload("test payload");
        testResponse.setStatus(Message.MessageStatus.PENDING);

        testRequest = new MessageRequest();
        testRequest.setTopic("test.topic");
        testRequest.setPayload("test payload");
        testRequest.setMaxRetries(3);
    }

    @Test
    void testCreateMessage_Success() throws Exception {
        // Given
        when(messageService.createMessage(any(MessageRequest.class), eq("system")))
                .thenReturn(testResponse);

        // When & Then
        mockMvc.perform(post("/api/v1/messages")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.topic").value("test.topic"))
                .andExpect(jsonPath("$.data.payload").value("test payload"));
    }

    @Test
    void testCreateMessage_ValidationError() throws Exception {
        // Given
        testRequest.setTopic("");  // Invalid: empty topic

        // When & Then
        mockMvc.perform(post("/api/v1/messages")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    void testGetAllMessages_Success() throws Exception {
        // Given
        when(messageService.getAllMessages())
                .thenReturn(Arrays.asList(testResponse));

        // When & Then
        mockMvc.perform(get("/api/v1/messages"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].topic").value("test.topic"));
    }

    @Test
    void testGetMessageById_Success() throws Exception {
        // Given
        when(messageService.getMessageById(1L)).thenReturn(testResponse);

        // When & Then
        mockMvc.perform(get("/api/v1/messages/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value(1));
    }

    @Test
    void testGetMessagesByTopic_Success() throws Exception {
        // Given
        when(messageService.getMessagesByTopic("test.topic"))
                .thenReturn(Arrays.asList(testResponse));

        // When & Then
        mockMvc.perform(get("/api/v1/messages/topic/test.topic"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].topic").value("test.topic"));
    }

    @Test
    void testGetMessagesByStatus_Success() throws Exception {
        // Given
        when(messageService.getMessagesByStatus(Message.MessageStatus.PENDING))
                .thenReturn(Arrays.asList(testResponse));

        // When & Then
        mockMvc.perform(get("/api/v1/messages/status/PENDING"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].status").value("PENDING"));
    }

    @Test
    void testProcessMessage_Success() throws Exception {
        // Given
        doNothing().when(messageService).processMessage(1L);

        // When & Then
        mockMvc.perform(post("/api/v1/messages/1/process"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }

    @Test
    void testDeleteMessage_Success() throws Exception {
        // Given
        doNothing().when(messageService).deleteMessage(1L, "system");

        // When & Then
        mockMvc.perform(delete("/api/v1/messages/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));
    }
}
