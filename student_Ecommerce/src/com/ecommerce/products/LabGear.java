package com.ecommerce.products;

public class LabGear extends product implements discountable {

    public LabGear(String name, double price, int quantity) {
        super(name, price, quantity);
    }
    @Override
    public double getDiscountRate() { 
        return 0.10; // 10% student discount on lab gear
    }
    @Override
    public void display() {
        System.out.println("Lab Gear: " + name + " - Rs." + price);
    }
    @Override
    public String getDiscountType() { return "Student Discount (10%)"; }
}