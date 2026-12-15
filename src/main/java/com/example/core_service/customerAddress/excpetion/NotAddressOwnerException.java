package com.example.core_service.customerAddress.excpetion;

public class NotAddressOwnerException extends RuntimeException {
    public NotAddressOwnerException(String message) {
        super(message);
    }
}
