package com.aledul.ecommerce_api.dto;

public record AddressResponseDTO(
        Long id,
        String street,
        String externalNumber,
        String internalNumber,
        String zipCode,
        String state,
        String city,
        String country,
        String neighborhood,
        String typeOfAddress,
        String references
) {
}
