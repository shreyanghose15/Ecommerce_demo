package com.ecommerce.products;

public class electronics extends product implements taxable {

    public electronics(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    @Override
    public double getTaxRate() { return 0.18; }

    @Override
    public void display() {
        System.out.println("Electronics: " + name + " - Rs." + price);
    }
    @Override
    public String getTaxType() { return "GST (18%)"; }
}