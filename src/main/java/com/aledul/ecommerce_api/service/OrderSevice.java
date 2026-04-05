package com.aledul.ecommerce_api.service;

import com.aledul.ecommerce_api.dto.order.CreateOrderRequestDTO;
import com.aledul.ecommerce_api.dto.order.OrderResponseDTO;
import com.aledul.ecommerce_api.entity.OrderStatus;

import java.util.List;
import java.util.UUID;

public interface OrderSevice {
    OrderResponseDTO createOrder(CreateOrderRequestDTO requestDTO);
    List<OrderResponseDTO> getMyOrders();
    List<OrderResponseDTO> getOrders();
    OrderResponseDTO getOrderById(UUID id);
    OrderResponseDTO updateStatus(UUID id, OrderStatus status);

}
