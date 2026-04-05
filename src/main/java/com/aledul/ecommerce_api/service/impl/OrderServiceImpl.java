package com.aledul.ecommerce_api.service.impl;

import com.aledul.ecommerce_api.dto.AddressResponseDTO;
import com.aledul.ecommerce_api.dto.order.CreateOrderRequestDTO;
import com.aledul.ecommerce_api.dto.order.OrderItemRequestDTO;
import com.aledul.ecommerce_api.dto.order.OrderItemResponseDTO;
import com.aledul.ecommerce_api.dto.order.OrderResponseDTO;
import com.aledul.ecommerce_api.entity.*;
import com.aledul.ecommerce_api.repository.CustomerRepository;
import com.aledul.ecommerce_api.repository.OrderRepository;
import com.aledul.ecommerce_api.repository.ProductRepository;
import com.aledul.ecommerce_api.repository.UserRepository;
import com.aledul.ecommerce_api.service.OrderSevice;
import org.aspectj.weaver.ast.Or;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderSevice {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public OrderServiceImpl(OrderRepository orderRepository, CustomerRepository customerRepository, ProductRepository productRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    @Override
    public OrderResponseDTO createOrder(CreateOrderRequestDTO requestDTO) {

        User user = getAuthenticatedUser();
        Customer customer = user.getCustomer();

        Address shippingAddress = customer.getAddresses().stream()
                .filter(address -> address.getId().equals(requestDTO.shippingAddressId()))
                .findFirst()
                .orElseThrow(()-> new IllegalArgumentException("La dirección no existe"));

        BigDecimal grandSubtotal = BigDecimal.ZERO;
        List<OrderItem> itemsToSave = new ArrayList<>();

        for (OrderItemRequestDTO itemRequestDTO : requestDTO.orderItems()){
            Product product = productRepository.findById(itemRequestDTO.productId())
                    .orElseThrow(()-> new IllegalArgumentException("El producto no existe"));

            if(itemRequestDTO.quantity() > product.getStock())
                throw new IllegalArgumentException("No hay stock suficiente para la order");

            product.setStock(product.getStock() - itemRequestDTO.quantity());
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequestDTO.quantity());
            orderItem.setUnitPrice(product.getPrice());

            BigDecimal itemSubtotal = product.getPrice().multiply(BigDecimal.valueOf(itemRequestDTO.quantity()));
            grandSubtotal = grandSubtotal.add(itemSubtotal);
            itemsToSave.add(orderItem);

        }

        BigDecimal taxes = grandSubtotal.multiply(BigDecimal.valueOf(0.16));
        BigDecimal total = grandSubtotal.add(taxes);

        Order order = new Order();
        order.setCustomer(customer);
        order.setShippingAddress(shippingAddress);
        order.setOrderItems(itemsToSave);
        order.setSubtotal(grandSubtotal);
        order.setTaxes(taxes);
        order.setTotal(total);

        itemsToSave.forEach(item->item.setOrder(order));

        Order savedOrder = orderRepository.save(order);

        return toResponseDTO(savedOrder);

    }

    @Override
    public List<OrderResponseDTO> getMyOrders() {
        User user = getAuthenticatedUser();
        Customer customer = user.getCustomer();

        return orderRepository.findByCustomerId(customer.getId())
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Override
    public List<OrderResponseDTO> getOrders() {
        return orderRepository.findAll()
                .stream().map(this::toResponseDTO)
                .toList();
    }


    @Override
    public OrderResponseDTO getOrderById(UUID id) {
        User user = getAuthenticatedUser();
        Order order = orderRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("La orden no existe"));

        if(user.getUserRole() != Role.ADMIN && !order.getCustomer().getId().equals(user.getCustomer().getId()))
            throw new IllegalArgumentException("No tienes permiso de ver esta orden");
        return toResponseDTO(order);
    }

    @Override
    public OrderResponseDTO updateStatus(UUID id, OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("La orden no existe"));
        if (order.getStatus() == OrderStatus.CANCELLED)
            throw new IllegalArgumentException("No se puede modificar una orden cancelada");
        order.setStatus(status);
        return toResponseDTO(orderRepository.save(order));
    }

    private OrderResponseDTO toResponseDTO(Order order){
        AddressResponseDTO addressResponseDTO = new AddressResponseDTO(
                order.getShippingAddress().getId(),
                order.getShippingAddress().getStreet(),
                order.getShippingAddress().getExternalNumber(),
                order.getShippingAddress().getInternalNumber(),
                order.getShippingAddress().getZipCode(),
                order.getShippingAddress().getState(),
                order.getShippingAddress().getCity(),
                order.getShippingAddress().getCountry(),
                order.getShippingAddress().getNeighborhood(),
                order.getShippingAddress().getTypeOfAddress(),
                order.getShippingAddress().getReferences()
        );

        List<OrderItemResponseDTO> itemResponseDTO = order.getOrderItems().stream()
                .map(item ->new OrderItemResponseDTO(
                        item.getId(),
                        item.getProduct().getId(),
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()))
                )).toList();
        return new OrderResponseDTO(
                order.getId(),
                order.getCustomer().getId(),
                order.getCustomer().getName(),
                order.getOrderDate(),
                order.getSubtotal(),
                order.getTaxes(),
                order.getTotal(),
                order.getStatus(),
                addressResponseDTO,
                itemResponseDTO


        );
    }

    private User getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new IllegalArgumentException("No autenticado");
        }
        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no válido"));
    }



}
