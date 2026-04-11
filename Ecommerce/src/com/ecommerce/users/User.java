package com.ecommerce.users;

public class User {
    protected String name;
    protected String email;
    protected String password;
    // New: Preloaded payment credentials
    protected String preloadedUPI;
    protected String preloadedCard;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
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
}