package com.ecommerce.products;

public class clothing extends product implements discountable {

    public clothing(String name, double price, int quantity) {
        super(name, price, quantity);
    }
    @Override
    public double getDiscountRate() { return 0.10; }
    @Override
    public void display() {
        System.out.println("Clothing: " + name + " - Rs." + price);
    }
    @Override
    public String getDiscountType() { return "Apparel Discount (10%)"; }
}