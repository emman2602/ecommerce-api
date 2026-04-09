package com.aledul.ecommerce_api.service;

public interface PaymentService {
    String processPayment(Double amount, String cardNumber);
}
