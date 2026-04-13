package com.ecommerce.payments;

public class UPI implements Payment {
    private String upiId;

    public UPI(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI (" + upiId + ")");
        return true; // Assume external gateway success
    }
}