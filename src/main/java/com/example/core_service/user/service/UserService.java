package com.example.core_service.user.service;

import com.example.core_service.common.exception.NotFoundException;
import com.example.core_service.common.responses.UserResponse;
import com.example.core_service.user.entity.User;
import com.example.core_service.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse getUserById(Integer id) {
        User user = userRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("User not found"));
        return UserResponse.from(user);
    }
}
