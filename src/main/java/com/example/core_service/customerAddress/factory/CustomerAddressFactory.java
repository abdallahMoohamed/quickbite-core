package com.example.core_service.customerAddress.factory;

import com.example.core_service.customerAddress.dto.CustomerAddressDto;
import com.example.core_service.customerAddress.entity.CustomerAddress;
import com.example.core_service.customerAddress.enums.AddressType;
import com.example.core_service.user.entity.User;
import org.springframework.stereotype.Component;

@Component
public class CustomerAddressFactory {
    public CustomerAddressFactory() {
    }

    // Add new address
    public CustomerAddress addAddress(CustomerAddressDto addAddressDto, User user) {
        CustomerAddress customerAddress = new CustomerAddress();
        customerAddress.setUser(user);
        customerAddress.setStreet(addAddressDto.street());
        customerAddress.setCity(addAddressDto.city());
        customerAddress.setCountry(addAddressDto.country());
        customerAddress.setBuilding(addAddressDto.building());
        customerAddress.setApartmentNumber(addAddressDto.apartmentNumber());
        customerAddress.setLabel(addAddressDto.label());
        customerAddress.setType(AddressType.valueOf(addAddressDto.type()));
        customerAddress.setLat(addAddressDto.lat());
        customerAddress.setLng(addAddressDto.lng());
        customerAddress.setDefault(addAddressDto.isDefault());
        return customerAddress;

    }

    // Update address
    public void updateAddress(CustomerAddressDto updateAddressDto, CustomerAddress oldAddress) {
        oldAddress.setStreet(updateAddressDto.street());
        oldAddress.setCity(updateAddressDto.city());
        oldAddress.setCountry(updateAddressDto.country());
        oldAddress.setBuilding(updateAddressDto.building());
        oldAddress.setApartmentNumber(updateAddressDto.apartmentNumber());
        oldAddress.setLabel(updateAddressDto.label());
        oldAddress.setType(AddressType.valueOf(updateAddressDto.type()));
        oldAddress.setLat(updateAddressDto.lat());
        oldAddress.setLng(updateAddressDto.lng());
        oldAddress.setDefault(updateAddressDto.isDefault());
    }

}
