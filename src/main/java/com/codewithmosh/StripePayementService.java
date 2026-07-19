package com.codewithmosh;

public class StripePayementService implements PaymentSevice {

    @Override
    public void processPayment(double amount){
         System.out.println("Stripe");
        System.out.println("Amount " + amount );
        //code to process payment
        
    }

}
