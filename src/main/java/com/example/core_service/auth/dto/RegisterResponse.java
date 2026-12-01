package com.example.core_service.auth.dto;


public record RegisterResponse(
        UserResponse user,
        String accessToken,
        String refreshToken
) {
}