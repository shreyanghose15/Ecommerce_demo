package com.ecommerce.users;

public interface Authenticatable {
    boolean login(String email, String password);
}