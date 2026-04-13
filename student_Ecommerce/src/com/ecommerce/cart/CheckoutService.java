package com.ecommerce.cart;

import com.ecommerce.payments.Payment;
import com.ecommerce.users.StudentManager; // Import the new manager

public class CheckoutService {

    // Now takes the StudentManager instead of the Scanner
    public void checkout(Cart cart, Payment payment, StudentManager studentManager) {
        
        double total = cart.calculateTotal();
        
        // Ask the StudentManager for the discount amount securely
        double studentDiscount = studentManager.calculateConcession(total);

        if (studentDiscount > 0) {
            System.out.println("✅ Active Student Concession Applied!");
            total = total - studentDiscount;
        }

        System.out.println("\nProcessing payment...");
        boolean paymentSuccessful = payment.pay(total);

        if (paymentSuccessful) {
            Bill bill = new Bill(total, cart, studentDiscount); 
            bill.generateBill();
            cart.clearCart(); 
        } else {
            System.out.println("\n❌ Transaction Failed. Your cart has been saved.");
        }
    }
}