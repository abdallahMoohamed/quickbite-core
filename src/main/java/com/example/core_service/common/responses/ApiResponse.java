package com.example.core_service.common.responses;

import java.util.Map;

public record ApiResponse<T>(
        boolean success,
        T body
) {
    public static <T> ApiResponse<T> success(T body) {
        return new ApiResponse<>(true, body);
    }

    public static ApiResponse<Map<String, String>> failure(String message) {
        return new ApiResponse<>(
                false,
                Map.of("message", message)
        );
    }
}