package com.codewithmosh.store;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private PaymentSevice paymentService;

    public OrderService(PaymentSevice paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder() {
        paymentService.processPayment(100);

    }
}
