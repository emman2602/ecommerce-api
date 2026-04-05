package com.aledul.ecommerce_api.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductRequestDTO (
        @NotBlank(message = "El SKU es obligatorio")
        String sku,
        @NotBlank(message = "El nombre es obligatorio")
        String name,
        String description,
        @Positive(message = "El precio debe ser mayor a cero")
        BigDecimal price,
        @NotNull(message = "El stock inicial es obligatorio")
        @Min(0)
        Integer stock,
        @NotNull(message = "La categoria es obligatoria")
        UUID categoryId,
        @NotNull(message = "La marca es obligatoria")
        UUID brandId
){}
