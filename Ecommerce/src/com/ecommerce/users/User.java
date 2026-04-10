package com.ecommerce.users;

public class User {
    protected String name;
    protected String email;
    protected String password;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public void display() {
        System.out.println("Name: " + name + ", Email: " + email);
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}