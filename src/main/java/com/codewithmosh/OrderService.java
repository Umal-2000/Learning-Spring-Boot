package com.codewithmosh;

public class OrderService {
    

    private PaymentSevice paymentService;

    public OrderService(PaymentSevice paymentService) {
            this.paymentService = paymentService;
    }

    public void placeOrder(){
        paymentService.processPayment(100);
        
    }
}
