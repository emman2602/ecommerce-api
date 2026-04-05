package com.aledul.ecommerce_api.service;

import com.aledul.ecommerce_api.dto.CustomerRequestDTO;
import com.aledul.ecommerce_api.dto.CustomerResponseDTO;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    CustomerResponseDTO createCustomer(CustomerRequestDTO requestDTO);
    List<CustomerResponseDTO> getCustomers();
    CustomerResponseDTO findCustomerById(UUID id);
    CustomerResponseDTO updateCustomer(UUID id, CustomerRequestDTO requestDTO);
    void deleteCustomer(UUID id);
}
