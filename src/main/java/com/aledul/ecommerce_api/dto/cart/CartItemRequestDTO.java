package com.aledul.ecommerce_api.dto.cart;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record CartItemRequestDTO(
        @NotNull UUID productId,
        @NotNull @Positive Integer quantity
) {
}
