package com.aledul.ecommerce_api.service.impl;

import com.aledul.ecommerce_api.dto.cart.CartItemRequestDTO;
import com.aledul.ecommerce_api.dto.cart.CartItemResponseDTO;
import com.aledul.ecommerce_api.dto.cart.CartResponseDTO;
import com.aledul.ecommerce_api.entity.Cart;
import com.aledul.ecommerce_api.entity.CartItem;
import com.aledul.ecommerce_api.repository.CartRepository;
import com.aledul.ecommerce_api.service.CartService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;

    public CartServiceImpl(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    public CartResponseDTO getMyCart() {
        String email = getAuthenticatedUserEmail();
        Cart cart = cartRepository.findById(email)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setId(email);
                    return newCart;
                });
        return toResponseDTO(cart);
    }

    @Override
    public CartResponseDTO addItemToCart(CartItemRequestDTO requestDTO) {
        String email = getAuthenticatedUserEmail();
        Cart cart = cartRepository.findById(email)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setId(email);
                    return newCart;
                });
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(cartItem ->
                        cartItem.getProductId().equals(requestDTO.productId()))
                .findFirst();

        if (existingItem.isPresent()){
            existingItem.get().setQuantity(existingItem.get().getQuantity()+ requestDTO.quantity());
        } else {
            cart.getItems().add((new CartItem(requestDTO.productId(), requestDTO.quantity())));
        }

        Cart savedCart = cartRepository.save(cart);
        return toResponseDTO(savedCart);

    }

    @Override
    public void clearCart() {
        String email = getAuthenticatedUserEmail();
        cartRepository.deleteById(email);
    }

    private String getAuthenticatedUserEmail(){
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    private CartResponseDTO toResponseDTO(Cart cart){
        List<CartItemResponseDTO> itemResponseDTOList = cart.getItems()
                .stream().map(cartItem -> new CartItemResponseDTO(
                        cartItem.getProductId(),
                        cartItem.getQuantity()
                )).toList();
        return new CartResponseDTO(
                cart.getId(),
                itemResponseDTOList
                );
    }
}
