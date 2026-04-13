package com.ecommerce.payments;

public class Wallet implements Payment {
    private double balance;

    public Wallet(double balance) {
        this.balance = balance;
    }

    public void addMoney(Payment method, double amount) {
        System.out.println("Processing Top-up...");
        method.pay(amount);
        this.balance += amount;
        System.out.println("Wallet Updated! Current Balance: Rs." + balance);
    }

    @Override
    public boolean pay(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Paid Rs." + amount + " using Wallet");
            System.out.println("Remaining Balance: Rs." + balance);
            return true; // SUCCESS
        } else {
            System.out.println("Insufficient Wallet Balance!");
            return false; // FAILURE
        }
    }
    // Add this getter method so the StudentManager can check the balance
    public double getBalance() {
        return this.balance;
    }
}