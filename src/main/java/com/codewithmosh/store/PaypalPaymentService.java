package com.codewithmosh.store;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class PaypalPaymentService implements PaymentSevice {

    @Override
    public void processPayment(double amount) {
        System.out.println("Paypal");
        System.out.println("Amount " + amount);

    }

}
