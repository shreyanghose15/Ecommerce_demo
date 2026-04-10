package com.ecommerce.users;

public class Admin extends User implements Authenticatable {

    public Admin(String name, String email, String password) {
        super(name, email, password);
    }

    @Override
    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public void manageProducts() {
        System.out.println("Admin managing products...");
    }
}