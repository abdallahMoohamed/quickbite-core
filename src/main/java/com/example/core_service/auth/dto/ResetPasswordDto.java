package com.example.core_service.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record ResetPasswordDto(
        @NotNull(message = "Email is required")
        @Email(message = "Email must be valid")
        String email,

        @NotNull(message = "OTP is required")
        @Pattern(regexp = "\\d{6}", message = "OTP must be a 6-digit number")
        String otp,

        @NotNull(message = "Password is required")
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9])\\S{8,64}$",
                message = "Password must be 8-64 characters with uppercase, lowercase, digit, special character and no spaces"
        )
        String password
) {
}
