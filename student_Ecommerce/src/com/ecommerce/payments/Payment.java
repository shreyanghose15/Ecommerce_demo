package com.ecommerce.payments;

public interface Payment {
    // Now returns true for success, false for failure
    boolean pay(double amount);
}