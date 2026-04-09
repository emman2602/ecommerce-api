package com.aledul.ecommerce_api.service;

import com.aledul.ecommerce_api.dto.cart.CartItemRequestDTO;
import com.aledul.ecommerce_api.dto.cart.CartResponseDTO;
import com.aledul.ecommerce_api.entity.CartItem;

import java.util.UUID;

public interface CartService {
    CartResponseDTO getMyCart();
    CartResponseDTO addItemToCart(CartItemRequestDTO requestDTO);
    void clearCart();

}
