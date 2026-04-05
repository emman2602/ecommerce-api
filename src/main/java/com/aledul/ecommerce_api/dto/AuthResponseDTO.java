package com.aledul.ecommerce_api.dto;

public record AuthResponseDTO(
        String token,
        String email,
        String role
) {}