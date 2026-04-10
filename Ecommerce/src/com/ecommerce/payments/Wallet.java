package com.ecommerce.payments;

public class Wallet implements Payment {

    private double balance;

    public Wallet(double balance) {
        this.balance = balance;
    }

    @Override
    public void pay(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Paid Rs." + amount + " using Wallet");
            System.out.println("Remaining Balance: Rs." + balance);
        } else {
            System.out.println("Insufficient Wallet Balance!");
        }
    }
}