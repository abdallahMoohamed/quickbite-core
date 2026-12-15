package com.example.core_service.customerAddress.responses;

import com.example.core_service.customerAddress.entity.CustomerAddress;
import com.example.core_service.customerAddress.enums.AddressType;
import com.example.core_service.user.responses.UserResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CustomerAddressResponse(
        Integer id,
        String label,
        String country,
        String city,
        String street,
        String building,
        String apartmentNumber,
        AddressType type,
        BigDecimal lat,
        BigDecimal lng,
        Boolean isDefault,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        UserResponse user
) {
    public static CustomerAddressResponse from(CustomerAddress customerAddress) {
        return new CustomerAddressResponse(
                customerAddress.getId(),
                customerAddress.getLabel(),
                customerAddress.getCountry(),
                customerAddress.getCity(),
                customerAddress.getStreet(),
                customerAddress.getBuilding(),
                customerAddress.getApartmentNumber(),
                customerAddress.getType(),
                customerAddress.getLat(),
                customerAddress.getLng(),
                customerAddress.getDefault(),
                customerAddress.getCreatedAt(),
                customerAddress.getUpdatedAt(),
                UserResponse.from(customerAddress.getUser())
        );
    }
}
