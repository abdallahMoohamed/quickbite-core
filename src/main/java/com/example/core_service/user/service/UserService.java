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

    public UserResponse updateUser(Integer id, User user) {
        // Find the existing user by ID
        User updatedUser = userRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new NotFoundException("User not found"));
        // Update the user data
        updatedUser.setName(user.getName() != null ? user.getName() : updatedUser.getName());
        updatedUser.setPhone(user.getPhone() != null ? user.getPhone() : updatedUser.getPhone());
        userRepository.save(updatedUser);
        // Return the updated user response
        return UserResponse.from(updatedUser);
    }
}
