package com.aledul.ecommerce_api.dto;

import java.util.UUID;

public record BrandResponseDTO(
        UUID id,
        String name,
        Boolean is_active
) {
}
