package com.secureauth.exception.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Map;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse(
        String message,
        boolean status,
        Integer statusCode,
        String errorCode,
        String path,
        Map<String, String> errors,
        LocalDateTime timestamp
) {
    public ApiResponse {
        timestamp = (timestamp == null) ? LocalDateTime.now() : timestamp;
    }

    public ApiResponse(String message, boolean status) {
        this(message, status, null, null, null, null, null);
    }

    public static ApiResponseBuilder success(String message) {
        return ApiResponse.builder().message(message).status(true);
    }

    public static ApiResponseBuilder failure(String message) {
        return ApiResponse.builder().message(message).status(false);
    }
}
