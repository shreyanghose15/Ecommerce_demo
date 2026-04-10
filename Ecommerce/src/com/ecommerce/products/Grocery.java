package com.ecommerce.products;

public class Grocery extends product {

    public Grocery(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    @Override
    public void display() {
        System.out.println("Grocery: " + name + " - Rs." + price);
    }
}