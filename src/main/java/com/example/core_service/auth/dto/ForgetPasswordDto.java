package com.example.core_service.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record ForgetPasswordDto(
        @NotNull(message = "Email is required")
        @Email(message = "Email must be valid")
        String email
) {
}
