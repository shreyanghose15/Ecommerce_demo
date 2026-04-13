package com.ecommerce.products;

public class Stationery extends product {

    public Stationery(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    @Override
    public void display() {
        System.out.println("Stationery: " + name + " - Rs." + price);
    }
}