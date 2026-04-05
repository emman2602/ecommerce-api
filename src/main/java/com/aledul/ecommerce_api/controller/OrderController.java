package com.aledul.ecommerce_api.controller;

import com.aledul.ecommerce_api.dto.order.CreateOrderRequestDTO;
import com.aledul.ecommerce_api.dto.order.OrderResponseDTO;
import com.aledul.ecommerce_api.entity.OrderStatus;
import com.aledul.ecommerce_api.service.OrderSevice;
import jakarta.validation.Valid;
import jdk.jshell.Snippet;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderSevice orderSevice;

    public OrderController(OrderSevice orderSevice) {
        this.orderSevice = orderSevice;
    }



    @GetMapping("/my-orders")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByCustomer(){
        List<OrderResponseDTO> orders = orderSevice.getMyOrders();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable UUID id){
        OrderResponseDTO order = orderSevice.getOrderById(id);
        return ResponseEntity.ok(order);
    }


    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(@Valid @RequestBody CreateOrderRequestDTO order){
        OrderResponseDTO response = orderSevice.createOrder(order);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getOrders(){
        List<OrderResponseDTO> orders = orderSevice.getOrders();
        return ResponseEntity.ok(orders);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<OrderResponseDTO> updateStatus(
            @PathVariable UUID id, @RequestParam OrderStatus status ){
        OrderResponseDTO order = orderSevice.updateStatus(id, status);
        return ResponseEntity.ok(order);
    }
}
