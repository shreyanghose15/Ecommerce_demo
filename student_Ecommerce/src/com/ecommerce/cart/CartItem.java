package com.ecommerce.cart;

import com.ecommerce.products.product;

public class CartItem {
    private product product;
    private int quantity;

    public CartItem(product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

   public void display() {
    // Change 'product' to 'product.name' to show the actual name
    System.out.println(product + " x " + quantity + " = Rs." + getTotalPrice());
}
}