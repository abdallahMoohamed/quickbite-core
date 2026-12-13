package com.example.core_service.auth.controller;

import com.example.core_service.auth.dto.*;
import com.example.core_service.common.responses.ApiResponse;
import com.example.core_service.common.responses.AuthResponse;
import com.example.core_service.auth.service.AuthService;
import com.example.core_service.common.responses.TokenResponse;
import com.example.core_service.common.responses.UserResponse;
import com.example.core_service.security.cookie.CookieUtils;
import com.example.core_service.user.entity.User;
import com.example.core_service.user.factory.UserFactory;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final UserFactory userFactory;
    private final CookieUtils cookieUtils;

    public AuthController(AuthService authService, UserFactory userFactory, CookieUtils cookieUtils) {
        this.authService = authService;
        this.userFactory = userFactory;
        this.cookieUtils = cookieUtils;
    }


    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterDto registerDto) {
        User newUser = userFactory.create(registerDto);
        UserResponse user = authService.createUser(newUser);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(user));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginDto loginDto,
            HttpServletResponse response
    ) {
        // Authenticate user and get tokens
        AuthResponse result = authService.login(loginDto.email(), loginDto.password());
        // Set cookies for access and refresh tokens
        cookieUtils.setAuthCookies(response, result.accessToken(), result.refreshToken());
        // Respond with user data
        return ResponseEntity.ok(ApiResponse.success(result));
    }

    @PostMapping("/forget-password")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<ApiResponse<Map<String, String>>> forgetPassword(
            @Valid @RequestBody
            ForgetPasswordDto forgetPasswordDto
    ) {
        authService.forgetPassword(forgetPasswordDto.email());
        return ResponseEntity.ok(ApiResponse.success("OTP sent to email"));
    }

    @PatchMapping("/reset-password")
    public ResponseEntity<ApiResponse<Map<String, String>>> resetPassword(
            @Valid @RequestBody
            ResetPasswordDto resetPasswordDto
    ) {
        authService.resetPassword(resetPasswordDto);
        return ResponseEntity.ok(ApiResponse.success("Password reset successfully!"));
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<ApiResponse<TokenResponse>> refreshAccessToken(
            HttpServletRequest request,
            HttpServletResponse response
    ) {
        // Extract refresh token from request
        String refreshToken = cookieUtils.getRefreshToken(request)
                .orElseThrow(() -> new BadCredentialsException("Refresh token is required"));
        // Refresh access token
        TokenResponse newAccessToken = authService.refreshAccessToken(refreshToken);
        // Set new access token in cookie
        cookieUtils.setAccessToken(response, newAccessToken.accessToken());
        // Respond with new access token
        return ResponseEntity.ok(ApiResponse.success(newAccessToken));
    }
}
