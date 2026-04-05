package com.aledul.ecommerce_api.dto.order;

import com.aledul.ecommerce_api.dto.AddressResponseDTO;
import com.aledul.ecommerce_api.entity.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OrderResponseDTO(
        UUID id,
        UUID customerId,
        String customerName,
        LocalDateTime orderDate,
        BigDecimal subtotal,
        BigDecimal taxes,
        BigDecimal total,
        OrderStatus status,
        AddressResponseDTO shippingAddress,
        List<OrderItemResponseDTO> orderItems
) {
}
