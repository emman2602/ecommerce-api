package com.aledul.ecommerce_api.dto;

import com.aledul.ecommerce_api.entity.Address;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record CustomerRequestDTO(
        @NotBlank(message = "El nombre es obligatorio")
        String name,
        @NotBlank(message = "EL numero de telefono es obligatorio")
        String phoneNumber,
        @Email @NotBlank String email,
        @NotBlank String password,
        @NotEmpty @Valid List<AddressRequestDTO> addresses
) { }
