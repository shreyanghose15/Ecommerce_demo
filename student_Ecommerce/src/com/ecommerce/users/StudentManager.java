package com.ecommerce.users;

import com.ecommerce.payments.*;
import java.util.Scanner;

public class StudentManager {
    private String studentId = "1234";
    private boolean isVerified = false;
    private Wallet studentWallet;

    public StudentManager() {
        // Initializes an empty student wallet. Students must top this up themselves.
        this.studentWallet = new Wallet(0); 
    }

    // The dedicated Student Section/Portal
    public void openPortal(Scanner scanner, Payment defaultPaymentMethod) {
        boolean exitPortal = false;
        while (!exitPortal) {
            System.out.println("\n---  STUDENT PORTAL  ---");
            System.out.println("1. Verify/Update Student I-Card");
            System.out.println("2. Check Student Wallet Balance");
            System.out.println("3. Top-up Student Wallet");
            System.out.println("4. Return to Main Menu");
            System.out.print("Enter choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter your College I-Card Number: ");
                    this.studentId = scanner.nextLine().trim();
                    if (!this.studentId.isEmpty()) {
                        this.isVerified = true;
                        System.out.println(" Student ID [" + this.studentId + "] Verified! You now get 20% off.");
                    }
                    break;
                case 2:
                    System.out.println("\n--- Wallet Status ---");
                    System.out.println("Verification: " + (isVerified ? " Active" : " Unverified"));
                    System.out.println("Balance: Rs." + studentWallet.getBalance());
                    break;
                case 3:
                    if (!isVerified) {
                        System.out.println(" Please verify your Student I-Card first (Option 1).");
                        break;
                    }
                    System.out.print("Enter amount to add to Student Wallet: Rs.");
                    double amt = scanner.nextDouble();
                    studentWallet.addMoney(defaultPaymentMethod, amt);
                    break;
                case 4:
                    exitPortal = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public boolean isVerified() { return isVerified; }
    
    public Wallet getWallet() { return studentWallet; }
    
    // Calculates the discount purely based on verification status
    public double calculateConcession(double totalAmount) {
        if (isVerified) {
            return totalAmount * 0.40; // 40% Mega Discount
        }
        return 0.0;
    }
}
