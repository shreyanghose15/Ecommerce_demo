package com.ecommerce.products;

public class electronics extends product implements taxable {

    public electronics(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    @Override
    public double calculateTax() {
        return price * 0.18; // 18% GST
    }

    @Override
    public void display() {
        System.out.println("Electronics: " + name + " - Rs." + price);
    }
}
