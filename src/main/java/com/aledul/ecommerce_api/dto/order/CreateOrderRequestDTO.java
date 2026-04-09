package com.aledul.ecommerce_api.dto.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record CreateOrderRequestDTO(

        @NotNull(message = "Debes seleccionar una dirección de envío")
        Long shippingAddressId,
        @NotBlank String cardNumber,
        @NotEmpty(message = "El carrito no puede estar vacio")
        @Valid
        List<OrderItemRequestDTO> orderItems

){
}
