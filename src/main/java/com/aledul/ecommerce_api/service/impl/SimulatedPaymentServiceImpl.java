package com.aledul.ecommerce_api.service.impl;

import com.aledul.ecommerce_api.service.PaymentService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class SimulatedPaymentServiceImpl implements PaymentService {
    @Override
    public String processPayment(Double amount, String cardNumber) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Error en la conexión con el banco");
        }

        if(cardNumber ==  null || cardNumber.length() != 16){
            throw new IllegalArgumentException("Tarjeta declinada: Número ni valido o sin fondos");
        }

        return "TXN-" + UUID.randomUUID().toString();
    }
}
