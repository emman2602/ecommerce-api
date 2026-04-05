package com.aledul.ecommerce_api.dto;

import com.aledul.ecommerce_api.entity.Address;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;

import java.util.List;
import java.util.UUID;

public record CustomerResponseDTO(
        UUID id,
        String name,
        String email,
        String phoneNumber,
        Boolean isActive,
        List<AddressResponseDTO> addresses
) { }
