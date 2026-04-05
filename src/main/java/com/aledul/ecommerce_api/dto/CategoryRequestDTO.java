package com.aledul.ecommerce_api.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoryRequestDTO(
        @NotBlank(message = "El nombre es obligatorio") String name,
        String description
) {
}
