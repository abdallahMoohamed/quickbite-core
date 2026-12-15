package com.example.core_service.customerAddress.repository;


import com.example.core_service.customerAddress.entity.CustomerAddress;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerAddressRepository extends JpaRepository<CustomerAddress, Integer> {
    Optional<CustomerAddress> findById(Integer id);


    List<CustomerAddress> findByUserId(Integer userId);


}
