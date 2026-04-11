package com.ecommerce.cart;

// FIX: Added missing imports to prevent "Cannot resolve symbol" errors
import com.ecommerce.products.discountable;
import com.ecommerce.products.product;
import com.ecommerce.products.taxable;

public class Bill {

    private double totalAmount;
    private Cart cart; // Added to hold the cart data

    // FIX: Constructor now accepts the Cart
    public Bill(double totalAmount, Cart cart) {
        this.totalAmount = totalAmount;
        this.cart = cart;
    }

    public void generateBill() {
        System.out.println("\n===== DETAILED BILL =====");
        
        // Loop through the items and print the breakdown
        for (CartItem item : cart.getItems()) {
            product p = item.getProduct();
            double basePrice = p.getPrice();
            int qty = item.getQuantity();
            
            // p.toString() gets the product name safely
            System.out.printf("Item: %-15s | Base: Rs.%.2f x %d%n", p.toString(), basePrice, qty);

            // Print Discount confirmation text
            if (p instanceof discountable) {
                discountable d = (discountable) p;
                double saved = d.applyDiscount(basePrice);
                System.out.printf("   [-] Discount      : -Rs.%.2f (per item)%n", saved);
            }

            // Print Tax confirmation text
            if (p instanceof taxable) {
                taxable t = (taxable) p;
                double tax = t.calculateTax(basePrice);
                System.out.printf("   [+] Tax           : +Rs.%.2f (per item)%n", tax);
            }
        }
        
        System.out.println("=========================");
        System.out.printf("TOTAL AMOUNT DUE: Rs.%.2f%n", totalAmount);
        System.out.println("=========================");
    }
}