package com.example.core_service.common.responses;


public record AuthResponse(
        UserResponse user,
        String accessToken,
        String refreshToken
) {
}