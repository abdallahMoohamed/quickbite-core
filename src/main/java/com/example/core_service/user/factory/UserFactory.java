package com.example.core_service.user.factory;


import com.example.core_service.auth.dto.RegisterDto;
import com.example.core_service.auth.dto.UpdateUserDto;
import com.example.core_service.user.entity.User;
import com.example.core_service.user.enums.SystemRole;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserFactory {
    private final PasswordEncoder passwordEncoder;

    public UserFactory(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public User create(RegisterDto userDto) {
        User newUser = new User();
        newUser.setName(userDto.name());
        newUser.setEmail(userDto.email());
        newUser.setPhone(userDto.phone());
        newUser.setRole(SystemRole.valueOf(userDto.role()));
        newUser.setPasswordHash(passwordEncoder.encode(userDto.password()));
        return newUser;
    }

    public User update(UpdateUserDto userDto) {
        User updatedUser = new User();
        updatedUser.setName(userDto.name());
        updatedUser.setPhone(userDto.phone());
        return updatedUser;
    }
}
