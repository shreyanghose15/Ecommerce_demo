package com.ecommerce.cart;

import com.ecommerce.payments.Payment;

public class CheckoutService {

    public void checkout(Cart cart, Payment payment) {

        double total = cart.calculateTotal();

        System.out.println("\nProcessing payment...");
        payment.pay(total);

        Bill bill = new Bill(total);
        bill.generateBill();
    }
}