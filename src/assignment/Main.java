package assignment;

import java.util.Scanner;

public class Main {

    private static void userFlow(User user, Scanner scanner, Cart cart, Inventory inventory) {
        while (true) {
            System.out.println("        USER MENU");
            System.out.println("--------------------------");
            System.out.println("1. VIEW CART");
            System.out.println("2. PLACE ORDER");
            System.out.println("3. ORDER HISTORY");
            System.out.println("4. USER LOGOUT");
            System.out.println("0. EXIT");
            System.out.println("--------------------------");
            System.out.print("Choose an option [1|2|3|4|0]: ");
            int select = validInt(scanner);
            switch (select) {
                case 1:
                    waitMessage();
                    cart.displayCartItems();
                    handleCartOperations(cart, scanner, user, inventory);
                    break;
                case 2:
                    waitMessage();
                    Order newOrder = new Order(cart, inventory); // Create a new order for placing
                    newOrder.placeOrder(); // Place order before payment
                    waitMessage();
                    break;
                case 3:
                    waitMessage();
                    Payment.displayOrderHistory(user.getUserID()); // Display order history for user
                    break;
                case 4:
                    waitMessage();
                    System.out.println("User logged out successfully.");
                    return;
                case 0:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    waitMessage();
                    System.out.println("Invalid option. Please choose 1, 2, or 0.");
                    break;
            }
        }
    }

    private static void handleCartOperations(Cart cart, Scanner scanner, User user, Inventory inventory) {
        while (true) {
            System.out.println("              CART MENU   ");
            System.out.println("----------------------------------");
            System.out.println("    1. CLEAR CART");
            System.out.println("    2. CHANGE QUANTITY");
            System.out.println("    3. DELETE ITEM");
            System.out.println("    4. PAYMENT");
            System.out.println("    5. GO BACK TO USER MENU");
            System.out.println("----------------------------------");
            System.out.print("Choose an option [1|2|3|4|5]: ");
            int cartOption = validInt(scanner);
            switch (cartOption) {
                case 1:
                    waitMessage();
                    cart.clearCart();
                    System.out.println("Cart cleared.");
                    break;
                case 2:
                    waitMessage();
                    cart.changeQuantity(scanner);
                    cart.displayCartItems();
                    break;
                case 3:
                    waitMessage();
                    cart.removeProductFromCart(scanner);
                    cart.displayCartItems();
                    break;
                case 4:
                    waitMessage();
                    if (cart.getCartItems().length > 0) { // Check if cart is not empty
                        Order newOrder = new Order(cart, inventory); // Create a new order reflecting current cart state
                        double totalAmount = cart.getTotalAmount(); // Calculate total amount from cart
                        Payment payment = new Payment(totalAmount, newOrder, cart, inventory); // Reinitialize payment with current total
                        boolean paymentSuccess = payment.processPayment(user.getUserID(), scanner);
                        if (paymentSuccess) {
                            System.out.println("Payment successful. Order placed.\n");
                            waitMessage();
                        } else {
                            System.out.println("Payment failed.");
                            waitMessage();
                        }
                    } else {
                        System.out.println("Cart is empty. Cannot proceed to payment.");
                        waitMessage();
                    }
                    break;
                case 5:
                    return; // Go back to the main menu
                default:
                    waitMessage();
                    System.out.println("Invalid option. Please choose 1, 2, 3, 4, or 5.");
                    break;
            }
        }
    }
    private static void adminFlow(Admin admin, Scanner scanner, Inventory inventory, User user) {
        admin.adminLogin(scanner);
        System.out.println(admin);
        waitMessage();
        while (true) {
            System.out.println("              ADMIN MENU  ");
            System.out.println("---------------------------------------");
            System.out.println("    1. UPDATE INVENTORY");
            System.out.println("    2. ADD PRODUCT");
            System.out.println("    3. DELETE PRODUCT");
            System.out.println("    4. USER INFORMATION");
            System.out.println("    5. PRODUCT SALES REPORT");
            System.out.println("    6. DISPLAY USER ORDER HISTORY");
            System.out.println("    7. ADMIN LOGOUT");
            System.out.println("    0. MAIN PAGE");
            System.out.println("---------------------------------------");
            System.out.print("Choose an option [1|2|3|4|5|6|7|0]: ");
            int choice = validInt(scanner);
            switch (choice) {
                case 1:
                    waitMessage();
                    inventory.displayInventory();
                    inventory.updateInventory();
                    break;
                case 2:
                    waitMessage();
                    inventory.displayInventory();
                    inventory.addInventory();
                    break;
                case 3:
                    waitMessage();
                    inventory.displayInventory();
                    System.out.print("Enter the product ID to delete: ");
                    String productID = scanner.nextLine();
                    boolean success = inventory.removeProductByID(productID);
                    if (success) {
                        System.out.println("Product with ID " + productID + " has been deleted.");
                    } else {
                        System.out.println("Product with ID " + productID + " not found.");
                    }
                    inventory.displayInventory();
                    break;
                case 4:
                    waitMessage();
                    user.displayUser();
                    waitMessage();
                    break;
                case 5:
                    waitMessage();
                    admin.salesReport();
                    waitMessage();
                    break;
                case 6:
                    waitMessage();
                    admin.displayAllUserOrderHistory();
                    waitMessage();
                    break;
                case 7:
                    System.out.println("\nLogged out successfully.");
                    waitMessage();
                    return;
                case 0:
                    waitMessage();
                    return;
                default:
                    waitMessage();
                    System.out.println("Invalid option. Please choose 1, 2, 3, 4, 5, 6, 7, or 0.");
                    break;
            }
        }

    }
    public static void main(String[] args) {
        User user = new User();
        Admin admin = new Admin();
        Inventory inventory = new Inventory();
        Cart cart = new Cart();
        Scanner scanner = new Scanner(System.in);
        System.out.println("WELCOME TO SMART GADGETS!");
        waitMessage();
        while (true) {
            System.out.println("        MAIN MENU");
            System.out.println("--------------------------");
            System.out.println("    1. REGISTER");
            System.out.println("    2. LOGIN");
            System.out.println("    3. ADMIN");
            System.out.println("    0. EXIT");
            System.out.println("--------------------------");
            System.out.print("Choose an option [1|2|3|0]: ");
            int choice = validInt(scanner);
            switch (choice) {
                case 1:
                    waitMessage();
                    user.register(scanner);
                    break;
                case 2:
                    waitMessage();
                    user.login(scanner);
                    if (user.getUsername() != null) {
                        System.out.println(user);
                        waitMessage();
                        userFlow(user, scanner, cart, inventory); // Remove order and payment objects from method arguments
                    }                 
                    break;// If login failed, return to main menu
                case 3:
                    waitMessage();
                    adminFlow(admin, scanner, inventory, user);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    waitMessage();
                    System.out.println("Invalid option. Please choose 1, 2, or 0.");
                    break;
            }
        }
    }
    // Method to display a wait message
    public static void waitMessage() {
        System.out.println("Press Enter to continue...");
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine(); // Wait for the user to press Enter
    }
    public static int validInt(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt(); // Try to read an integer
            } catch (java.util.InputMismatchException e) {
                System.out.println("Please enter a valid number."); // Error message
                scanner.next(); // Clear the invalid input
            } finally {
                scanner.nextLine(); // Consume newline character
            }
        }
    }
}