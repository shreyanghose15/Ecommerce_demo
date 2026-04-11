import com.ecommerce.cart.*;
import com.ecommerce.payments.*;
import com.ecommerce.products.*;
import com.ecommerce.users.*;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        userManager userManager = new userManager();
        
        // Initialize with a default wallet for the session
        // In a real app, this balance would be part of the User or a Database
        Wallet userWallet = new Wallet(5000); 

        // ===== INITIAL SEED DATA =====
        Address defaultAddr = new Address("Pune", "MH", "411001");
        Customer u1 = new Customer("Shreyan", "user1@mail.com", "1234", defaultAddr);
        u1.setPaymentCredentials("shreyan@upi", "1234-5678-9012");
        userManager.addUser(u1);

       // ===== electronics =====
        product e1 = new electronics("Laptop", 50000, 100);
        product e2 = new electronics("Smartphone", 25000, 100);
        product e3 = new electronics("Headphones", 3000, 100);
        product e4 = new electronics("Smartwatch", 8000, 100);

        // ===== clothing =====
        product c1 = new clothing("Shirt", 2000, 100);
        product c2 = new clothing("Jeans", 3000, 100);
        product c3 = new clothing("Jacket", 5000, 100);
        product c4 = new clothing("T-shirt", 1000, 100);
        // ===== GROCERY =====
        product g1 = new Grocery("Rice", 100, 100);
        product g2 = new Grocery("Wheat", 80, 100);
        product g3 = new Grocery("Milk", 50, 100);
        product g4 = new Grocery("Eggs", 120, 100);
        // ===== BOOKS =====
        product b1 = new Book("Java Book", 500, 100);
        product b2 = new Book("DSA Guide", 700, 100);
        product b3 = new Book("AI Basics", 900, 100);
        product b4 = new Book("Math Handbook", 400, 100);

        product[] products = {
            e1, e2, e3, e4,
            c1, c2, c3, c4,
            g1, g2, g3, g4,
            b1, b2, b3, b4
        };
        while (true) {
            System.out.println("\n===== WELCOME TO CHAMBAL.COM =====");
            System.out.println("1. Register New User");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            
            int initChoice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (initChoice == 1) {
                // FEATURE: Adding New Users
                System.out.print("Enter Name: "); String name = sc.nextLine();
                System.out.print("Enter Email: "); String email = sc.nextLine();
                System.out.print("Enter Password: "); String pass = sc.nextLine();
                System.out.print("Preload UPI ID: "); String upi = sc.nextLine();
                System.out.print("Preload Card Number: "); String card = sc.nextLine();

                Customer newUser = new Customer(name, email, pass, defaultAddr);
                newUser.setPaymentCredentials(upi, card);
                userManager.addUser(newUser);
                System.out.println("Registration Successful! Please login.");
                continue;

            } else if (initChoice == 3) {
                System.out.println("Exiting...");
                break;
            }

            // ===== LOGIN SESSION =====
            System.out.print("Email: "); String email = sc.nextLine();
            System.out.print("Password: "); String password = sc.nextLine();
            User loggedIn = userManager.loginUser(email, password);

            if (loggedIn == null) {
                System.out.println("Invalid credentials!");
                continue;
            }

            System.out.println("\nLogin Successful!");
            loggedIn.display();
            Cart cart = new Cart();
            boolean session = true;

            while (session) {
                System.out.println("\n--- USER MENU ---");
                System.out.println("1. View Products");
                System.out.println("2. Add to Cart");
                System.out.println("3. View Cart");
                System.out.println("4. Add Money to Wallet (Top-up)");
                System.out.println("5. Checkout");
                System.out.println("6. Logout");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("\n--- ALL PRODUCTS ---");
                        for (int i = 0; i < products.length; i++) {
                            System.out.print((i + 1) + ". ");
                            products[i].display();
                        }
                        break;

                    case 2:
                        System.out.print("Enter product number: ");
                        int idx = sc.nextInt();
                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();
                        if (idx > 0 && idx <= products.length) {
                            cart.addProduct(products[idx - 1], qty);
                            System.out.println("Added to cart!");
                        }
                        break;

                    case 3:
                        cart.showCart();
                        break;

                    case 4:
                        // FEATURE: Top-up Wallet using Preloaded Payment Methods
                        System.out.println("\nSelect Top-up Source:");
                        System.out.println("1. Preloaded UPI (" + loggedIn.getPreloadedUPI() + ")");
                        System.out.println("2. Preloaded Card (" + loggedIn.getPreloadedCard() + ")");
                        int sourceChoice = sc.nextInt();
                        System.out.print("Enter Amount to Add: ");
                        double amount = sc.nextDouble();

                        Payment topUpMethod;
                        if (sourceChoice == 1) {
                            topUpMethod = new UPI(loggedIn.getPreloadedUPI());
                        } else {
                            topUpMethod = new CreditCard(loggedIn.getPreloadedCard());
                        }

                        userWallet.addMoney(topUpMethod, amount);
                        break;

                    case 5:
                        System.out.println("\nSelect Payment Method: 1. UPI 2. Card 3. Wallet");
                        int payChoice = sc.nextInt();
                        sc.nextLine();
                        Payment payment = null;
                        if (payChoice == 3) payment = userWallet;
                        else if (payChoice == 1) payment = new UPI(loggedIn.getPreloadedUPI());
                        else payment = new CreditCard(loggedIn.getPreloadedCard());

                        CheckoutService cs = new CheckoutService();
                        cs.checkout(cart, payment);
                        break;

                    case 6:
                        session = false;
                        break;
                }
            }
        }
        sc.close();
    }
}