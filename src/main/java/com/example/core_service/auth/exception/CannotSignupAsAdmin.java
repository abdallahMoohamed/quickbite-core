package com.example.core_service.auth.exception;

public class CannotSignupAsAdmin extends RuntimeException {
    public CannotSignupAsAdmin(String message) {
        super(message);
    }
}
