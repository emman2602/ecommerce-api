package com.aledul.ecommerce_api.dto.cart;

import java.util.List;

public record CartResponseDTO(
        String id,
        List<CartItemResponseDTO> items
) {
}
