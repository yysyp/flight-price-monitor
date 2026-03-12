package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.MessageRequest;
import com.example.demo.dto.MessageResponse;
import com.example.demo.entity.Message;
import com.example.demo.service.MessageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse as ApiResponseDoc;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Message controller
 */
@RestController
@RequestMapping("/api/v1/messages")
@Tag(name = "Message", description = "Message management APIs")
public class MessageController {

    @Autowired
    private MessageService messageService;

    /**
     * Create a new message
     */
    @PostMapping
    @Operation(summary = "Create a new message", description = "Create a new message with topic and payload")
    @ApiResponses(value = {
            @ApiResponseDoc(responseCode = "200", description = "Message created successfully",
                    content = @Content(schema = @Schema(implementation = ApiResponse.class))),
            @ApiResponseDoc(responseCode = "400", description = "Invalid request")
    })
    public ResponseEntity<ApiResponse<MessageResponse>> createMessage(
            @Valid @RequestBody MessageRequest request) {
        
        MessageResponse response = messageService.createMessage(request, "system");
        return ResponseEntity.ok(ApiResponse.success("Message created successfully", response));
    }

    /**
     * Get all messages
     */
    @GetMapping
    @Operation(summary = "Get all messages", description = "Retrieve all messages")
    @ApiResponses(value = {
            @ApiResponseDoc(responseCode = "200", description = "Messages retrieved successfully")
    })
    public ResponseEntity<ApiResponse<List<MessageResponse>>> getAllMessages() {
        List<MessageResponse> messages = messageService.getAllMessages();
        return ResponseEntity.ok(ApiResponse.success(messages));
    }

    /**
     * Get message by ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get message by ID", description = "Retrieve a specific message by its ID")
    @ApiResponses(value = {
            @ApiResponseDoc(responseCode = "200", description = "Message retrieved successfully"),
            @ApiResponseDoc(responseCode = "404", description = "Message not found")
    })
    public ResponseEntity<ApiResponse<MessageResponse>> getMessageById(
            @Parameter(description = "Message ID") @PathVariable Long id) {
        
        MessageResponse message = messageService.getMessageById(id);
        return ResponseEntity.ok(ApiResponse.success(message));
    }

    /**
     * Get messages by topic
     */
    @GetMapping("/topic/{topic}")
    @Operation(summary = "Get messages by topic", description = "Retrieve messages by topic name")
    public ResponseEntity<ApiResponse<List<MessageResponse>>> getMessagesByTopic(
            @Parameter(description = "Topic name") @PathVariable String topic) {
        
        List<MessageResponse> messages = messageService.getMessagesByTopic(topic);
        return ResponseEntity.ok(ApiResponse.success(messages));
    }

    /**
     * Get messages by status
     */
    @GetMapping("/status/{status}")
    @Operation(summary = "Get messages by status", description = "Retrieve messages by status")
    public ResponseEntity<ApiResponse<List<MessageResponse>>> getMessagesByStatus(
            @Parameter(description = "Message status") @PathVariable String status) {
        
        Message.MessageStatus messageStatus = Message.MessageStatus.valueOf(status.toUpperCase());
        List<MessageResponse> messages = messageService.getMessagesByStatus(messageStatus);
        return ResponseEntity.ok(ApiResponse.success(messages));
    }

    /**
     * Process a message immediately
     */
    @PostMapping("/{id}/process")
    @Operation(summary = "Process a message", description = "Manually trigger message processing")
    @ApiResponses(value = {
            @ApiResponseDoc(responseCode = "200", description = "Message processed successfully"),
            @ApiResponseDoc(responseCode = "404", description = "Message not found")
    })
    public ResponseEntity<ApiResponse<Void>> processMessage(
            @Parameter(description = "Message ID") @PathVariable Long id) {
        
        messageService.processMessage(id);
        return ResponseEntity.ok(ApiResponse.success("Message processing triggered", null));
    }

    /**
     * Delete a message
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a message", description = "Delete a message by ID")
    @ApiResponses(value = {
            @ApiResponseDoc(responseCode = "200", description = "Message deleted successfully"),
            @ApiResponseDoc(responseCode = "404", description = "Message not found")
    })
    public ResponseEntity<ApiResponse<Void>> deleteMessage(
            @Parameter(description = "Message ID") @PathVariable Long id) {
        
        messageService.deleteMessage(id, "system");
        return ResponseEntity.ok(ApiResponse.success("Message deleted successfully", null));
    }
}
