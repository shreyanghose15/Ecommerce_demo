package com.ecommerce.products;

public class product {
    protected String name;
    protected double price;
    protected int quantity;    //Represents stock in inventory
    public product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    // New method: Reduce stock after checkout
    public boolean reduceStock(int amount) {
        if (this.quantity >= amount) {
            this.quantity -= amount;
            return true;
        }
        return false;
    }
    public void display() {
        System.out.println(name + " - Rs." + price + " (Qty: " + quantity + ")");
    }
    public double getPrice() {
        return price;
    }
    // Add this inside product.java
    @Override
    public String toString() {
        return this.name;
    }
}

    
