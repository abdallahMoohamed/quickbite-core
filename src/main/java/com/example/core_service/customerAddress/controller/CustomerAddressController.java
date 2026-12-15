package com.example.core_service.customerAddress.controller;


import com.example.core_service.common.responses.ApiResponse;
import com.example.core_service.customerAddress.dto.CustomerAddressDto;
import com.example.core_service.customerAddress.entity.CustomerAddress;
import com.example.core_service.customerAddress.factory.CustomerAddressFactory;
import com.example.core_service.customerAddress.responses.CustomerAddressResponse;
import com.example.core_service.customerAddress.service.CustomerAddressService;
import com.example.core_service.security.custom_user.CustomUserDetails;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customer/address")
public class CustomerAddressController {

    private final CustomerAddressService customerAddressService;
    private final CustomerAddressFactory customerAddressFactory;

    public CustomerAddressController(
            CustomerAddressService customerAddressService,
            CustomerAddressFactory customerAddressFactory
    ) {
        this.customerAddressService = customerAddressService;
        this.customerAddressFactory = customerAddressFactory;
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<CustomerAddressResponse> addAddress(
            @Valid @RequestBody CustomerAddressDto addAddressDto,
            @AuthenticationPrincipal CustomUserDetails currentUser
    ) {
        CustomerAddress customerAddress = customerAddressFactory.addAddress(addAddressDto, currentUser.getUser());
        CustomerAddressResponse result = customerAddressService.addAddress(customerAddress);
        return ApiResponse.success(result);
    }

    @GetMapping()
    public ApiResponse<List<CustomerAddressResponse>> getMyAddresses(
            @AuthenticationPrincipal CustomUserDetails currentUser
    ) {
        List<CustomerAddressResponse> addresses = customerAddressService.getMyAddresses(currentUser.getUser());
        return ApiResponse.success(addresses);
    }

    @PutMapping("/{addressId}")
    public ApiResponse<CustomerAddressResponse> updateAddress(
            @Valid @RequestBody CustomerAddressDto updateAddressDto,
            @AuthenticationPrincipal CustomUserDetails currentUser,
            @PathVariable Integer addressId
    ) {
        CustomerAddressResponse result = customerAddressService.updateAddress(updateAddressDto, addressId, currentUser.getId());
        return ApiResponse.success(result);
    }

    @DeleteMapping("/{addressId}")
    public ApiResponse<Map<String, String>> deleteAddress(
            @AuthenticationPrincipal CustomUserDetails currentUser,
            @PathVariable Integer addressId
    ) {
        customerAddressService.deleteAddress(addressId, currentUser.getId());
        return ApiResponse.success("Address Deleted Successfully!");
    }
}
