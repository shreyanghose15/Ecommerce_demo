package com.ecommerce.products;

public class Book extends product implements discountable {

    public Book(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    @Override
    public double getDiscountRate() { return 0.05; }

    @Override
    public void display() {
        System.out.println("Book: " + name + " - Rs." + price);
    }
    @Override
    public String getDiscountType() { return "Book Discount (5%)"; }
}