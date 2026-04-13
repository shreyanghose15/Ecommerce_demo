package com.ecommerce.products;

public interface taxable {
    double getTaxRate();
    String getTaxType(); // Added to identify the tax in the bill
    
    default double calculateTax(double price) {
        return price * getTaxRate();
    }
}