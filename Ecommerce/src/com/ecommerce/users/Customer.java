package com.ecommerce.users;

public class Customer extends User implements Authenticatable {

    private Address address;

    public Customer(String name, String email, String password, Address address) {
        super(name, email, password);
        this.address = address;
    }

    @Override
    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public void showAddress() {
        address.display();
    }
}