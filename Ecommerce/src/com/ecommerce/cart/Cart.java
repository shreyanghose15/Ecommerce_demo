package com.ecommerce.cart;

import com.ecommerce.products.*;
import java.util.ArrayList;

public class Cart {

    private ArrayList<CartItem> items = new ArrayList<>();
    // Add product
    public void addProduct(product product, int quantity) {
        items.add(new CartItem(product, quantity));
    }
    // Remove product
    public void removeProduct(product product) {
        items.removeIf(item -> item.getProduct().equals(product));
    }
    // Show cart
    public void showCart() {
        System.out.println("\n--- CART ---");
        for (CartItem item : items) {
            item.display();
        }
    }
    
    // Calculate total
   public double calculateTotal() {
        double total = 0;

        for (CartItem item : items) {
            product p = item.getProduct();
            double unitPrice = p.getPrice();
            double discountAmount = 0;
            double taxAmount = 0;

            // 1. Calculate Discount first (if applicable)
            if (p instanceof discountable) {
                discountAmount = ((discountable) p).applyDiscount(unitPrice);
            }

            // 2. Calculate Tax on the price (if applicable)
            if (p instanceof taxable) {
                taxAmount = ((taxable) p).calculateTax(unitPrice);
            }

            // 3. Final Unit Price = Base - Discount + Tax
            double finalUnitPrice = unitPrice - discountAmount + taxAmount;
            
            total += finalUnitPrice * item.getQuantity();
        }
        return total;
   }
   // Add this to the bottom of Cart.java before the final closing brace }
    public ArrayList<CartItem> getItems() {
        return items;
    }
    // Add this to the bottom of Cart.java
    public void clearCart() {
        items.clear();
        System.out.println("Your cart has been cleared.");
    }
}