package com.example.core_service.user.repository;

import com.example.core_service.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmailAndDeletedAtIsNull(String email);
    
    Optional<User> findByIdAndDeletedAtIsNull(Integer id);

    boolean existsByEmailAndDeletedAtIsNull(String email);

    boolean existsByEmailOrPhoneAndDeletedAtIsNull(String email, String phone);

}
