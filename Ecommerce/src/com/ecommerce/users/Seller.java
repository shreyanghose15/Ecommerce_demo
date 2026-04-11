package com.ecommerce.users;

public class Seller extends User implements Authenticatable {

    public Seller(String name, String email, String password) {
        super(name, email, password);
    }

    @Override
    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public void addProduct() {
        System.out.println("Seller adding product...");
    }
}