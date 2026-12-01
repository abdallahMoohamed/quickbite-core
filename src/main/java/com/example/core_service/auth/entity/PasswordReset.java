package com.example.core_service.auth.entity;

import com.example.core_service.user.entity.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(
        name = "password_resets",
        indexes = {@Index(name = "idx_password_resets_user_id", columnList = "user_id")}
)
public class PasswordReset {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "otp_hash", nullable = false)
    private String otpHash;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(name = "consumed_at", nullable = false)
    private LocalDateTime consumedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        consumedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        consumedAt = LocalDateTime.now();
    }

    private boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }

    // Setters
    public void setOtpHash(String otpHash) {
        this.otpHash = otpHash;
    }

    // Getters
    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public Integer getId() {
        return id;
    }

    public String getOtpHash() {
        return otpHash;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getConsumedAt() {
        return consumedAt;
    }
}
