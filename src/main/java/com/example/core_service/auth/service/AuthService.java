package com.example.core_service.auth.service;

import com.example.core_service.auth.dto.RegisterDto;
import com.example.core_service.auth.dto.RegisterResponse;
import com.example.core_service.auth.dto.UserResponse;
import com.example.core_service.auth.exception.CannotSignupAsAdmin;
import com.example.core_service.security.custom_user.CustomUserDetails;
import com.example.core_service.security.jwt.JwtService;
import com.example.core_service.user.enums.SystemRole;
import com.example.core_service.user.factory.UserFactory;
import com.example.core_service.common.exception.AlreadyExistsException;
import com.example.core_service.user.entity.User;
import com.example.core_service.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final UserFactory userFactory;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, UserFactory userFactory, JwtService jwtService) {
        this.userRepository = userRepository;
        this.userFactory = userFactory;
        this.jwtService = jwtService;
    }

    // Register a new user
    public RegisterResponse createUser(User user) {
        // 1. Check SystemRole to prevent users from signing up as admin
        if (user.getRole() == null || user.getRole().equals(SystemRole.system_admin)) {
            throw new CannotSignupAsAdmin("Cannot sign up as admin");
        }

        // 2. Check if the email already exists
        boolean emailExists = userRepository.existsByEmailOrPhoneAndDeletedAtIsNull(user.getEmail(), user.getPhone());
        if (emailExists) throw new AlreadyExistsException("User with this email already exists");

        // 3. save user to the database
        User savedUser = userRepository.save(user);

        // 4. Convert User to CustomUserDetails
        CustomUserDetails userDetails = new CustomUserDetails(savedUser);

        // 5. Generate access and refresh tokens
        String accessToken = jwtService.generateAccessToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        // 6. Return the user response
        return new RegisterResponse(UserResponse.from(savedUser), accessToken, refreshToken);
    }
}
