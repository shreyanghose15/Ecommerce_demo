package com.ecommerce.cart;

public class Bill {

    private double totalAmount;

    public Bill(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void generateBill() {
        System.out.println("\n===== BILL =====");
        System.out.println("Total Amount: Rs." + totalAmount);
        System.out.println("================");
    }
}