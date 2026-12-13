package com.example.core_service.user.controller;


import com.example.core_service.auth.dto.UpdateUserDto;
import com.example.core_service.common.responses.ApiResponse;
import com.example.core_service.common.responses.AuthResponse;
import com.example.core_service.common.responses.UserResponse;
import com.example.core_service.security.custom_user.CustomUserDetails;
import com.example.core_service.user.entity.User;
import com.example.core_service.user.factory.UserFactory;
import com.example.core_service.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    private final UserFactory userFactory;

    public UserController(UserService userService, UserFactory userFactory) {
        this.userService = userService;
        this.userFactory = userFactory;
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getMe(@AuthenticationPrincipal CustomUserDetails currentUser) {
        UserResponse userResponse = userService.getUserById(currentUser.getId());
        return ResponseEntity.ok(ApiResponse.success(userResponse));
    }

    @PatchMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> updateMe(
            @AuthenticationPrincipal CustomUserDetails currentUser,
            @Valid @RequestBody UpdateUserDto updateUserDto
    ) {
        User user = userFactory.update(updateUserDto);
        UserResponse updatedUser = userService.updateUser(currentUser.getId(), user);
        return ResponseEntity.ok(ApiResponse.success(updatedUser));
    }
}
