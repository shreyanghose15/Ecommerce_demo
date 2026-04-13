package com.ecommerce.payments;

public class CreditCard implements Payment {
    private String cardId;

    public CreditCard(String upiId) {
        this.cardId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Card (" + cardId + ")");
        return true; // Assume external gateway success
    }
}