package com.ecommerce.users;

import com.ecommerce.products.product;
import java.util.ArrayList;

public class Seller extends User implements Authenticatable {
    private boolean isVendor; // True for Vendors, False for Student Second-Hand Sellers

    public Seller(String name, String email, String password, boolean isVendor) {
        super(name, email, password);
        this.isVendor = isVendor;
    }

    @Override
    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public boolean isVendor() { return isVendor; }

    // Method to add items dynamically to the store's global catalog
    public void postItemForSale(ArrayList<product> globalCatalog, String itemName, double price, int qty) {
        String displayName;
        
        // Differentiate between Vendor items and Second-Hand Student items
        if (isVendor) {
            displayName = "[Vendor New] " + itemName;
        } else {
            // Drops the price slightly as a standard rule for second-hand, and tags the seller
            displayName = "[Used] " + itemName + " (Seller: " + this.name + ")";
        }

        // Create a base product and add it to the global list
        product newItem = new product(displayName, price, qty);
        globalCatalog.add(newItem);
        
        System.out.println("\n Successfully listed to the catalog: " + displayName);
    }
}