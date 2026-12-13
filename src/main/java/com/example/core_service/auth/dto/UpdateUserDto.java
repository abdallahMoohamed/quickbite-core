package com.example.core_service.auth.dto;

import jakarta.validation.constraints.Size;

public record UpdateUserDto(
        @Size(max = 100)
        String name,

        @Size(min = 10, max = 11, message = "Phone must be between 10 and 11 characters long")
        String phone
) {
}
