
import java.util.Scanner;

import com.ecommerce.products.*;
import com.ecommerce.cart.*;
import com.ecommerce.users.*;
import com.ecommerce.payments.*;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===== USERS =====
        Address addr1 = new Address("Pune", "MH", "411001");
        Address addr2 = new Address("Mumbai", "MH", "400001");
        Address addr3 = new Address("Delhi", "DL", "110001");

        Customer u1 = new Customer("Shreyan", "user1@mail.com", "1234", addr1);
        Customer u2 = new Customer("Rahul", "user2@mail.com", "1111", addr2);
        Customer u3 = new Customer("Priya", "user3@mail.com", "2222", addr3);

        userManager userManager = new userManager();
        userManager.addUser(u1);
        userManager.addUser(u2);
        userManager.addUser(u3);

        // ===== LOGIN =====
        System.out.println("===== LOGIN =====");
        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        User loggedIn = userManager.loginUser(email, password);

        if (loggedIn == null) {
            System.out.println("Invalid credentials!");
            sc.close();
            return;
        }

        System.out.println("\nLogin Successful!");
        loggedIn.display();

        // ===== CART =====
        Cart cart = new Cart();

        // ===== electronics =====
        product e1 = new electronics("Laptop", 50000, 1);
        product e2 = new electronics("Smartphone", 25000, 1);
        product e3 = new electronics("Headphones", 3000, 1);
        product e4 = new electronics("Smartwatch", 8000, 1);

        // ===== clothing =====
        product c1 = new clothing("Shirt", 2000, 1);
        product c2 = new clothing("Jeans", 3000, 1);
        product c3 = new clothing("Jacket", 5000, 1);
        product c4 = new clothing("T-shirt", 1000, 1);

        // ===== GROCERY =====
        product g1 = new Grocery("Rice", 100, 1);
        product g2 = new Grocery("Wheat", 80, 1);
        product g3 = new Grocery("Milk", 50, 1);
        product g4 = new Grocery("Eggs", 120, 1);

        // ===== BOOKS =====
        product b1 = new Book("Java Book", 500, 1);
        product b2 = new Book("DSA Guide", 700, 1);
        product b3 = new Book("AI Basics", 900, 1);
        product b4 = new Book("Math Handbook", 400, 1);

        product[] products = {
            e1, e2, e3, e4,
            c1, c2, c3, c4,
            g1, g2, g3, g4,
            b1, b2, b3, b4
        };

        // ===== MENU =====
        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. View products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- ALL productS ---");
                    for (int i = 0; i < products.length; i++) {
                        System.out.print((i + 1) + ". ");
                        products[i].display();
                    }
                    break;

                case 2:
                    System.out.print("Enter product number: ");
                    int index = sc.nextInt();

                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();

                    if (index > 0 && index <= products.length) {
                        cart.addProduct(products[index - 1], qty);
                        System.out.println("Added to cart!");
                    } else {
                        System.out.println("Invalid product!");
                    }
                    break;

                case 3:
                    cart.showCart();
                    break;

                case 4:
                    System.out.println("\nSelect Payment Method:");
                    System.out.println("1. UPI");
                    System.out.println("2. Credit Card");
                    System.out.println("3. Wallet");

                    int payChoice = sc.nextInt();
                    sc.nextLine();

                    Payment payment = null;

                    switch (payChoice) {
                        case 1:
                            System.out.print("Enter UPI ID: ");
                            payment = new UPI(sc.nextLine());
                            break;

                        case 2:
                            System.out.print("Enter Card Number: ");
                            payment = new CreditCard(sc.nextLine());
                            break;

                        case 3:
                            payment = new Wallet(10000);
                            break;
                    }

                    if (payment != null) {
                        CheckoutService cs = new CheckoutService();
                        cs.checkout(cart, payment);
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using E-Commerce System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}