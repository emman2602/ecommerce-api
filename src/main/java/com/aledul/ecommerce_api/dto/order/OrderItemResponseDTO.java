package com.aledul.ecommerce_api.dto.order;

import java.math.BigDecimal;
import java.util.UUID;

public record OrderItemResponseDTO(
        Long id,
        UUID productId,
        String productName,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal subtotal
) {
}
