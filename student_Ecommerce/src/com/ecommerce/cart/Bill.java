package com.ecommerce.cart;

import com.ecommerce.products.discountable;
import com.ecommerce.products.product;
import com.ecommerce.products.taxable;

public class Bill {

    private double finalAmountDue;
    private Cart cart;
    private double studentDiscount; // Added to hold the concession amount

    // Updated constructor
    public Bill(double finalAmountDue, Cart cart, double studentDiscount) {
        this.finalAmountDue = finalAmountDue;
        this.cart = cart;
        this.studentDiscount = studentDiscount;
    }

    public void generateBill() {
        System.out.println("\n===== 📄 DETAILED INVOICE 📄 =====");
        
        for (CartItem item : cart.getItems()) {
            product p = item.getProduct();
            double basePrice = p.getPrice();
            int qty = item.getQuantity();
            
            System.out.printf("Item: %-20s | Base: Rs.%.2f x %d%n", p.toString(), basePrice, qty);

            if (p instanceof discountable) {
                discountable d = (discountable) p;
                System.out.printf("   [-] Item Discount : -Rs.%.2f (per item)%n", d.applyDiscount(basePrice));
            }

            if (p instanceof taxable) {
                taxable t = (taxable) p;
                System.out.printf("   [+] Item Tax      : +Rs.%.2f (per item)%n", t.calculateTax(basePrice));
            }
        }
        
        System.out.println("==================================");
        
        // Calculate what the total would have been without the student discount
        double subTotal = finalAmountDue + studentDiscount;
        System.out.printf("CART SUBTOTAL      : Rs.%.2f%n", subTotal);
        
        // Explicitly show the student savings if they entered an ID
        if (studentDiscount > 0) {
            System.out.printf("🎓 STUDENT I-CARD  : -Rs.%.2f%n", studentDiscount);
        }
        
        System.out.println("----------------------------------");
        System.out.printf("FINAL AMOUNT DUE   : Rs.%.2f%n", finalAmountDue);
        System.out.println("==================================");
    }
}