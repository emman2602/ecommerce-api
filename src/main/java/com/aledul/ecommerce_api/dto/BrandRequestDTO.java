package com.aledul.ecommerce_api.dto;

import jakarta.validation.constraints.NotBlank;

public record BrandRequestDTO(
        @NotBlank(message = "El nombre de la marca es obigatorio")
        String name
) {
}
