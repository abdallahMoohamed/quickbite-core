package com.example.core_service.auth.controller;

import com.example.core_service.auth.dto.RegisterDto;
import com.example.core_service.auth.dto.RegisterResponse;
import com.example.core_service.auth.service.AuthService;
import com.example.core_service.user.entity.User;
import com.example.core_service.user.factory.UserFactory;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final UserFactory userFactory;

    public AuthController(AuthService authService, UserFactory userFactory) {
        this.authService = authService;
        this.userFactory = userFactory;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterResponse register(@Valid @RequestBody RegisterDto registerDto) {
        // Validate user by factory class and create a new User entity
        User newUser = userFactory.create(registerDto);
        // Return the response from AuthService
        return authService.createUser(newUser);
    }


}
