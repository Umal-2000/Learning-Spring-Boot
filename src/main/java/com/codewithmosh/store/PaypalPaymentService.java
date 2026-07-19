package com.codewithmosh.store;

import com.codewithmosh.PaymentSevice;

public class PaypalPaymentService implements PaymentSevice {

    @Override
    public void processPayment(double amount) {
        System.out.println("Paypal");
        System.out.println("Amount " + amount);

    }

}
