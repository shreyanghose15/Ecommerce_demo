package com.ecommerce.products;

public class product {
    protected String name;
    protected double price;
    protected int quantity;

    public product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void display() {
        System.out.println(name + " - Rs." + price + " (Qty: " + quantity + ")");
    }

    public double getPrice() {
        return price;
    }
}