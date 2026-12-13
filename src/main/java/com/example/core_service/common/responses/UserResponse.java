package com.example.core_service.common.responses;

import com.example.core_service.user.entity.User;
import com.example.core_service.user.enums.SystemRole;

public record UserResponse(
        Integer id,
        String name,
        String email,
        String phone,
        SystemRole role
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole()
        );
    }
}