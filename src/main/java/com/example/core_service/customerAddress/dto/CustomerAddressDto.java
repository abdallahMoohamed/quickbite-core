package com.example.core_service.customerAddress.dto;

import com.example.core_service.common.validation.ValidEnum;
import com.example.core_service.customerAddress.enums.AddressType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CustomerAddressDto(
        @NotNull(message = "Label is required")
        @Size(max = 100)
        String label,

        @NotNull(message = "Country is required")
        @Size(max = 50)
        String country,

        @NotNull(message = "City is required")
        @Size(max = 50)
        String city,

        @NotNull(message = "Street is required")
        @Size(max = 100)
        String street,

        @Size(max = 50)
        String building,

        @Size(max = 50)
        String apartmentNumber,

        @NotNull(message = "Address type is required")
        @ValidEnum(enumClass = AddressType.class)
        String type,

        BigDecimal lat,
        BigDecimal lng,
        Boolean isDefault
) {
}
