package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Message creation request
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageRequest {

    @NotBlank(message = "Topic cannot be blank")
    private String topic;

    @NotBlank(message = "Payload cannot be blank")
    private String payload;

    private String headers;

    private Integer maxRetries;
}
