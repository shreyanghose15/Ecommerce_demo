package com.ecommerce.cart;

import com.ecommerce.payments.Payment;

public class CheckoutService {

    public void checkout(Cart cart, Payment payment) {
        
        // 1. Calculate the total
        double total = cart.calculateTotal();

        // 2. Process the payment
        System.out.println("\nProcessing payment...");
        payment.pay(total);

        // 3. Generate the bill
        Bill bill = new Bill(total, cart); 
        bill.generateBill();
        
        // 4. FIX: Clear the cart after the successful transaction
        cart.clearCart(); 
    }
}