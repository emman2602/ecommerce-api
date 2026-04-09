package com.aledul.ecommerce_api.dto.cart;

import java.util.UUID;

public record CartItemResponseDTO(
        UUID productId,
        Integer quantity
) {
}
