package com.ecommerce.products;

public interface discountable {
    // Returns the discount rate (e.g., 0.10 for 10%)
    double getDiscountRate();
    String getDiscountType();

    // Default method to calculate discount amount based on price
    default double applyDiscount(double price) {
        return price * getDiscountRate();
    }
    
}