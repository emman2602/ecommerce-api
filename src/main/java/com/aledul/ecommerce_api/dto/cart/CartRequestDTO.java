package com.aledul.ecommerce_api.dto.cart;

import com.aledul.ecommerce_api.entity.CartItem;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;

import java.util.ArrayList;
import java.util.List;

public record CartRequestDTO(
        @Valid List<CartItem> items
) {
}
