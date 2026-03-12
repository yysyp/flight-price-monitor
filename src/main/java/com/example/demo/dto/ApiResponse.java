package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

/**
 * Unified API Response structure
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private Boolean success;
    private String code;
    private String message;
    private Instant timestamp;
    private String traceId;
    private T data;
    private Meta meta;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Meta {
        private Integer pageNumber;
        private Integer pageSize;
        private Integer totalPages;
        private Long totalElements;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ErrorDetail {
        private String field;
        private String code;
        private String message;
    }

    /**
     * Create success response
     */
    public static <T> ApiResponse<T> success(T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setCode("200");
        response.setMessage("Success");
        response.setTimestamp(Instant.now());
        response.setTraceId(getTraceId());
        response.setData(data);
        return response;
    }

    /**
     * Create success response with message
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setCode("200");
        response.setMessage(message);
        response.setTimestamp(Instant.now());
        response.setTraceId(getTraceId());
        response.setData(data);
        return response;
    }

    /**
     * Create error response
     */
    public static <T> ApiResponse<T> error(String code, String message) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setSuccess(false);
        response.setCode(code);
        response.setMessage(message);
        response.setTimestamp(Instant.now());
        response.setTraceId(getTraceId());
        return response;
    }

    /**
     * Create error response with details
     */
    public static <T> ApiResponse<T> error(String code, String message, List<ErrorDetail> errors) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setSuccess(false);
        response.setCode(code);
        response.setMessage(message);
        response.setTimestamp(Instant.now());
        response.setTraceId(getTraceId());
        response.setData(null);
        response.setErrors(errors);
        return response;
    }

    private static String getTraceId() {
        // In production, this should come from MDC or request header
        return java.util.UUID.randomUUID().toString();
    }
}
