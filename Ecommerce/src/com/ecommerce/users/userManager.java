package com.ecommerce.users;

import java.util.ArrayList;

public class userManager {

    private ArrayList<User> users;

    public userManager() {
        users = new ArrayList<>();
    }

    // Add/Register user
    public void addUser(User user) {
        users.add(user);
    }

    // Login method
    public User loginUser(String email, String password) {

        for (User u : users) {
            if (u.getEmail().equals(email) && u.getPassword().equals(password)) {
                return u;
            }
        }

        return null; // if not found
    }
}