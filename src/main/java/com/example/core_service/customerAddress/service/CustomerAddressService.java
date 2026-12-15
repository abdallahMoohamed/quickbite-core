package com.example.core_service.customerAddress.service;

import com.example.core_service.common.exception.NotFoundException;
import com.example.core_service.customerAddress.dto.CustomerAddressDto;
import com.example.core_service.customerAddress.entity.CustomerAddress;
import com.example.core_service.customerAddress.excpetion.NotAddressOwnerException;
import com.example.core_service.customerAddress.factory.CustomerAddressFactory;
import com.example.core_service.customerAddress.repository.CustomerAddressRepository;
import com.example.core_service.customerAddress.responses.CustomerAddressResponse;
import com.example.core_service.user.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerAddressService {
    private final CustomerAddressRepository customerAddressRepository;
    private final CustomerAddressFactory customerAddressFactory;

    public CustomerAddressService(
            CustomerAddressRepository customerAddressRepository,
            CustomerAddressFactory customerAddressFactory
    ) {
        this.customerAddressRepository = customerAddressRepository;
        this.customerAddressFactory = customerAddressFactory;
    }

    // Add new address
    public CustomerAddressResponse addAddress(CustomerAddress customerAddress) {
        // Create the new address in the database
        CustomerAddress createdAddress = customerAddressRepository.save(customerAddress);

        // Respond with the created address
        return CustomerAddressResponse.from(createdAddress);
    }

    // Get my addresses
    public List<CustomerAddressResponse> getMyAddresses(User user) {
        // Get all addresses by user id
        List<CustomerAddressResponse> addresses = customerAddressRepository.findByUserId(user.getId())
                .stream()
                .map(CustomerAddressResponse::from)
                .toList();

        // Return all addresses for the user
        return addresses;
    }

    // Update address
    public CustomerAddressResponse updateAddress(CustomerAddressDto updateAddressDto, Integer addressId, Integer userId) {
        // Find address by id
        CustomerAddress oldAddress = customerAddressRepository.findById(addressId)
                .orElseThrow(() -> new NotFoundException("Customer Address not found"));
        // Check the user is owner for this address
        if (!userId.equals(oldAddress.getUser().getId()))
            throw new NotAddressOwnerException("You are not the owner of this address");
        // Update new address
        customerAddressFactory.updateAddress(updateAddressDto, oldAddress);
        customerAddressRepository.save(oldAddress);
        // Respond with updated address data
        return CustomerAddressResponse.from(oldAddress);
    }

    // Delete address
    public void deleteAddress(Integer addressId, Integer userId) {
        // Find address by id
        CustomerAddress address = customerAddressRepository.findById(addressId)
                .orElseThrow(() -> new NotFoundException("Customer Address not found"));
        // Check the user is owner for this address
        if (!userId.equals(address.getUser().getId()))
            throw new NotAddressOwnerException("You are not the owner of this address");
        // Delete address from DB
        customerAddressRepository.delete(address);
    }
}
