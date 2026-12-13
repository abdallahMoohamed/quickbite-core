package com.example.core_service.common.responses;

import java.util.Map;

public record ApiResponse<T>(
        boolean success,
        T data
) {
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, data);
    }

    public static ApiResponse<Map<String, String>> success(String message) {
        return new ApiResponse<>(
                true,
                Map.of("message", message)
        );
    }

    public static ApiResponse<Map<String, String>> failure(String message) {
        return new ApiResponse<>(
                false,
                Map.of("message", message)
        );
    }
}