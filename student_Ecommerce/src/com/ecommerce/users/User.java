package com.ecommerce.users;

import com.ecommerce.cart.Cart; // Add this import

public class User {
    protected String name;
    protected String email;
    protected String password;
    protected String preloadedUPI;
    protected String preloadedCard;
    
    // NEW: Persistent state variables scoped to the user
    protected Cart cart;
    protected StudentManager studentManager;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        
        // Initialize them once when the account is created
        this.cart = new Cart();
        this.studentManager = new StudentManager();
    }

    public void setPaymentCredentials(String upi, String card) {
        this.preloadedUPI = upi;
        this.preloadedCard = card;
    }

    public String getPreloadedUPI() { return preloadedUPI; }
    public String getPreloadedCard() { return preloadedCard; }

    public void display() {
        System.out.println("Name: " + name + ", Email: " + email);
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    
    // NEW: Getters for the persistent session objects
    public Cart getCart() { return cart; }
    public StudentManager getStudentManager() { return studentManager; }
}