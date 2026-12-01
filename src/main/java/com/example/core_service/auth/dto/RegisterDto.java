package com.example.core_service.auth.dto;

import com.example.core_service.common.validation.ValidEnum;
import com.example.core_service.user.enums.SystemRole;
import jakarta.validation.constraints.*;

public record RegisterDto(
        @NotNull(message = "Name is required")
        @Size(max = 100)
        String name,

        @NotNull(message = "Email is required")
        @Email(message = "Email must be valid")
        String email,

        @NotNull(message = "Phone is required")
        @Size(min = 10, max = 11, message = "Phone must be between 10 and 11 characters long")
        String phone,

        @NotNull(message = "Password is required")
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9])\\S{8,64}$",
                message = "Password must be 8-64 characters with uppercase, lowercase, digit, special character and no spaces"
        )
        String password,

        @NotNull(message = "Role is required")
        @ValidEnum(enumClass = SystemRole.class)
        String role
) {
}