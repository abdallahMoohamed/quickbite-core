package com.example.core_service.auth.responses;


import com.example.core_service.user.responses.UserResponse;

public record AuthResponse(
        UserResponse user,
        String accessToken,
        String refreshToken
) {
}