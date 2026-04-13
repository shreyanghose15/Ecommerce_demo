package com.ecommerce.payments;

public class PaymentService {

    public boolean processPayment(Payment payment, double amount) {

        System.out.println("\nInitiating payment...");

        payment.pay(amount);

        System.out.println("Payment successful!");

        return true; 
    }
}