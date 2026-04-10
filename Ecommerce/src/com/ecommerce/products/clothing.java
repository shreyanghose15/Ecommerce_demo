package com.ecommerce.products;

public class clothing extends product implements discountable {

    public clothing(String name, double price, int quantity) {
        super(name, price, quantity);
    }
    @Override
    public double applyDiscount() {
        return price * 0.10; // 10% discount
    }
    @Override
    public void display() {
        System.out.println("Clothing: " + name + " - Rs." + price);
    }
}