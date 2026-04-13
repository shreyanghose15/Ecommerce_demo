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

       // ===== ELECTRONICS & COMPONENTS =====
        product e1 = new electronics("Arduino Uno R3 Kit", 2500, 100);
        product e2 = new electronics("Mini CRO (Oscilloscope)", 8500, 100);
        product e3 = new electronics("FM/AM Receiver Module", 800, 100);
        product e4 = new electronics("Scientific Calculator", 1200, 100);
        product e5 = new electronics("Amazon Kindle", 12000, 100);

        // ===== LAB GEAR =====
        product c1 = new LabGear("White Lab Coat", 600, 100);
        product c2 = new LabGear("Safety Goggles", 150, 100);
        product c3 = new LabGear("Workshop Apron", 300, 100);
        product c4 = new LabGear("Anti-Static Wrist Strap", 200, 100);

        // ===== STATIONERY & TOOLS =====
        product g1 = new Stationery("Mini Drafter", 250, 100);
        product g2 = new Stationery("A4 Drawing Sheet Ream", 300, 100);
        product g3 = new Stationery("Breadboard & Jumper Wires", 150, 100);
        product g4 = new Stationery("Engineering Drawing File", 120, 100);

        // ===== TEXTBOOKS =====
        product b1 = new Book("Java Backend Programming", 550, 100);
        product b2 = new Book("IoT and Smart Systems", 650, 100);
        product b3 = new Book("Signals & Communication Systems", 750, 100);
        product b4 = new Book("Financial Management Basics", 450, 100);

        ArrayList<product> catalog = new ArrayList<>(Arrays.asList(
            e1, e2, e3, e4, e5,
            c1, c2, c3, c4,
            g1, g2, g3, g4,
            b1, b2, b3, b4
        ));
        while (true) {
            System.out.println("\n===== WELCOME TO CampusCart =====");
            System.out.println("1. Register New User");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            
            int initChoice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (initChoice == 1) {
                System.out.println("Select Account Type:");
                System.out.println("1. Customer");
                System.out.println("2. Student Seller (Second-Hand)");
                System.out.println("3. Official Vendor");
                int roleChoice = sc.nextInt();
                sc.nextLine(); // consume newline

                System.out.print("Enter Name: "); String name = sc.nextLine();
                System.out.print("Enter Email: "); String email = sc.nextLine();
                System.out.print("Enter Password: "); String pass = sc.nextLine();

                if (roleChoice == 1) {
                    System.out.print("Preload UPI ID: "); String upi = sc.nextLine();
                    System.out.print("Preload Card Number: "); String card = sc.nextLine();
                    Customer newUser = new Customer(name, email, pass, defaultAddr);
                    newUser.setPaymentCredentials(upi, card);
                    userManager.addUser(newUser);
                } else if (roleChoice == 2) {
                    // Create Student Seller (isVendor = false)
                    Seller newStudentSeller = new Seller(name, email, pass, false);
                    userManager.addUser(newStudentSeller);
                } else if (roleChoice == 3) {
                    // Create Official Vendor (isVendor = true)
                    Seller newVendor = new Seller(name, email, pass, true);
                    userManager.addUser(newVendor);
                }
                
                System.out.println("Registration Successful! Please login.");
                continue;
            }

            else if (initChoice == 3) {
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
            
            // ================= SELLER DASHBOARD =================
            if (loggedIn instanceof Seller) {
                Seller activeSeller = (Seller) loggedIn;
                boolean sellerSession = true;
                
                while (sellerSession) {
                    System.out.println("\n--- SELLER DASHBOARD ---");
                    System.out.println("1. Post New Item for Sale");
                    System.out.println("2. Logout");
                    System.out.print("Enter choice: ");
                    int selChoice = sc.nextInt();
                    sc.nextLine(); // consume newline
                    
                    if (selChoice == 1) {
                        System.out.print("Enter Product Name: ");
                        String pName = sc.nextLine();
                        System.out.print("Enter Selling Price: Rs.");
                        double pPrice = sc.nextDouble();
                        System.out.print("Enter Quantity Available: ");
                        int pQty = sc.nextInt();
                        
                        // Push the item dynamically to the global catalog!
                        activeSeller.postItemForSale(catalog, pName, pPrice, pQty);
                    } else if (selChoice == 2) {
                        sellerSession = false;
                        System.out.println("Logging out Seller...");
                    }
                }
                continue; // Skip the customer shopping menu and go back to login screen
            }
            
            // FIX: Retrieve the saved cart and student profile from the user!
            Cart cart = loggedIn.getCart();
            StudentManager studentManager = loggedIn.getStudentManager();

            boolean session = true;

            while (session) {
                System.out.println("\n--- USER MENU ---");
                System.out.println("1. View Products");
                System.out.println("2. Add to Cart");
                System.out.println("3. View Cart");
                System.out.println("4. Add Money to Standard Wallet (Top-up)");
                System.out.println("5. Checkout");
                System.out.println("6. Open Student Portal"); 
                System.out.println("7. Logout");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("\n--- ALL PRODUCTS ---");
                        for (int i = 0; i < catalog.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            catalog.get(i).display();
                        }
                        break;

                    case 2:
                        System.out.print("Enter product number: ");
                        int idx = sc.nextInt();
                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();
                        if (idx > 0 && idx <= catalog.size() ){
                            cart.addProduct(catalog.get(idx - 1), qty);
                            System.out.println("Added to cart!");
                        }
                        break;

                    case 3:
                        cart.showCart();
                        break;

                    case 4:
                        // Standard Wallet Top-up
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
                        // Checkout using the new StudentManager logic
                        if (cart.getItems().isEmpty()) {
                            System.out.println("Your cart is empty! Add some engineering supplies first.");
                            break;
                        }
                        
                        System.out.println("\nSelect Payment Method:");
                        System.out.println("1. Preloaded UPI\n2. Preloaded Card\n3. Standard Wallet\n4. Student Wallet");
                        int payChoice = sc.nextInt();
                        sc.nextLine(); // Clear scanner buffer

                        Payment payment = null;
                        if (payChoice == 1) payment = new UPI(loggedIn.getPreloadedUPI());
                        else if (payChoice == 2) payment = new CreditCard(loggedIn.getPreloadedCard());
                        else if (payChoice == 3) payment = userWallet;
                        else if (payChoice == 4) payment = studentManager.getWallet();

                        CheckoutService cs = new CheckoutService();
                        cs.checkout(cart, payment, studentManager); 
                        break;

                    case 6:
                        // Open the Student Portal
                        Payment defaultTopUpMethod = new UPI(loggedIn.getPreloadedUPI());
                        studentManager.openPortal(sc, defaultTopUpMethod);
                        break;

                    case 7:
                        session = false;
                        System.out.println("Logging out...");
                        break;
                        
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            }
        }
        sc.close();
    }
}