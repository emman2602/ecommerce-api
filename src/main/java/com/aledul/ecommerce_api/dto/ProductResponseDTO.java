package com.aledul.ecommerce_api.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductResponseDTO(
        UUID id,
        String sku,
        String name,
        String description,
        BigDecimal price,
        Integer stock,
        String imageUrl,
        String brand,
        String category,
        Boolean isActive
) {
}
