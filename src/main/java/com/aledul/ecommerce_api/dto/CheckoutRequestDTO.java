package com.aledul.ecommerce_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CheckoutRequestDTO(
        @NotNull Long shippingAddressId,
        @NotBlank String cardNumber
        ) {
}
