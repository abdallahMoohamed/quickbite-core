package com.example.core_service.auth.service;

import com.example.core_service.auth.dto.ResetPasswordDto;
import com.example.core_service.common.responses.AuthResponse;
import com.example.core_service.common.responses.TokenResponse;
import com.example.core_service.common.responses.UserResponse;
import com.example.core_service.auth.exception.CannotSignupAsAdmin;
import com.example.core_service.auth.exception.InvalidCredentialsException;
import com.example.core_service.common.exception.NotFoundException;
import com.example.core_service.redis.service.OtpService;
import com.example.core_service.security.custom_user.CustomUserDetails;
import com.example.core_service.security.jwt.JwtService;
import com.example.core_service.user.enums.SystemRole;
import com.example.core_service.common.exception.AlreadyExistsException;
import com.example.core_service.user.entity.User;
import com.example.core_service.user.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final OtpService otpService;
    private final PasswordEncoder passwordEncoder;
    private final UserDetailsService userDetailsService;


    public AuthService(
            UserRepository userRepository,
            JwtService jwtService,
            AuthenticationManager authenticationManager,
            OtpService otpService,
            PasswordEncoder passwordEncoder,
            UserDetailsService userDetailsService
    ) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.otpService = otpService;
        this.passwordEncoder = passwordEncoder;
        this.userDetailsService = userDetailsService;
    }

    // Register a new user
    public UserResponse createUser(User user) {
        // 1. Check SystemRole to prevent users from signing up as admin
        if (user.getRole() == null || user.getRole().equals(SystemRole.system_admin)) {
            throw new CannotSignupAsAdmin("Cannot sign up as admin");
        }

        // 2. Check if the email already exists
        boolean emailExists = userRepository.existsByEmailOrPhoneAndDeletedAtIsNull(user.getEmail(), user.getPhone());
        if (emailExists) throw new AlreadyExistsException("User with this email already exists");

        // 3. save user to the database
        User savedUser = userRepository.save(user);

        // 6. Return the user response
        return UserResponse.from(savedUser);
    }

    // Login
    public AuthResponse login(String email, String password) {
        try {
            // 1. Find the user by email and check password matches
            Authentication authentication = this.authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password)
            );

            // 2. Convert User to CustomUserDetails
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

            // 3. Generate access and refresh tokens
            String accessToken = jwtService.generateAccessToken(userDetails);
            String refreshToken = jwtService.generateRefreshToken(userDetails);

            // 4. Return the user response
            return new AuthResponse(UserResponse.from(userDetails.getUser()), accessToken, refreshToken);
        } catch (Exception e) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
    }

    // Forget password
    public void forgetPassword(String email) {
        // 1. Check if the user exists
        boolean userExists = userRepository.existsByEmailAndDeletedAtIsNull(email);
        if (!userExists) throw new NotFoundException("User with this email does not exist");

        // 2. Generate OTP and save it in Redis
        String otp = otpService.generateOtp(email);

        // 3. Send OTP to user's email TODO
        System.out.println("Sent OTP:" + otp);
    }

    // Reset password
    public void resetPassword(ResetPasswordDto resetPasswordDto) {
        // 1. Check if the user exists
        User user = userRepository.findByEmailAndDeletedAtIsNull(resetPasswordDto.email())
                .orElseThrow(() -> new NotFoundException("User with this email does not exist"));
        // 2. Verify OTP with email
        otpService.verifyOtp(resetPasswordDto.email(), resetPasswordDto.otp());
        // 3. Hash password
        String hashedPassword = passwordEncoder.encode(resetPasswordDto.password());
        // 4. Update password in the database
        user.setPasswordHash(hashedPassword);
        userRepository.save(user);

    }

    // Refresh token
    public TokenResponse refreshAccessToken(String refreshToken) {
        // Extract username from refresh token
        String username = jwtService.extractUsername(refreshToken);
        if (username == null) {
            throw new InvalidCredentialsException("Invalid refresh token");
        }
        // Validate refresh token
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        if (!jwtService.isRefreshTokenValid(refreshToken, userDetails)) {
            throw new InvalidCredentialsException("Invalid refresh token");
        }
        // Generate new access token
        String newAccessToken = jwtService.generateAccessToken((CustomUserDetails) userDetails);
        // Return new access token
        return new TokenResponse(newAccessToken);
    }
}
