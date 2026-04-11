package com.ecommerce.payments;

public class DebitCard implements Payment {

    private String cardNumber;

    public DebitCard(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Debit Card (" + cardNumber + ")");
    }
}