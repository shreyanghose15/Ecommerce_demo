package com.ecommerce.users;

public class Customer extends User implements Authenticatable {
    private String savedUPI;
    private String savedCard;

    public Customer(String name, String email, String password, Address address) {
        super(name, email, password);
    }

    // Preload methods
    public void setSavedPayment(String upi, String card) {
        this.savedUPI = upi;
        this.savedCard = card;
    }

    public String getSavedUPI() { return savedUPI; }
    public String getSavedCard() { return savedCard; }

    @Override
    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }
}