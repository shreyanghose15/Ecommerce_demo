package com.ecommerce.cart;

import java.util.ArrayList;
import com.ecommerce.products.*;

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
            double price = p.getPrice();

            // Apply discount
            if (p instanceof discountable) {
                price -= ((discountable) p).applyDiscount();
            }

            // Add tax
            if (p instanceof taxable) {
                price += ((taxable) p).calculateTax();
            }

            total += price * item.getQuantity();
        }

        return total;
    }
}