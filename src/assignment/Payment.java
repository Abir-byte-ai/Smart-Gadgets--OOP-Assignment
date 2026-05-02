package assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Payment {

    private String paymentID;
    private static int paymentCounter = 1;
    private double totalAmount;
    private Order order;
    private Cart cart;
    private Inventory inventory;

    private static Map<String, List<Order>> orderHistory = new HashMap<>();

    private static Product[] itemBuy = new Product[100];
    private static int itemBuyCount = 0;

    // Fixed admin credentials for authentication
    private static final String ADMIN_ID = "admin";
    private static final String ADMIN_PASSWORD = "admin";

    // Constructor to generate Payment ID and set total amount
    public Payment(double totalAmount, Order order, Cart cart, Inventory inventory) {
        this.totalAmount = totalAmount;
        this.order = order;
        this.cart = cart;
        this.inventory = inventory;
    }

    public static Map<String, List<Order>> getOrderHistory() {
        return orderHistory;
    }

    public Payment() {
        this.totalAmount = 0.0; // Default amount
    }

    // Method to generate a unique payment ID
    private String generatePaymentID() {
        return "PAY" + (paymentCounter++);
    }

    public String getPaymentID() {
        return paymentID;
    }

    public static Product[] getItemBuy() {
        return itemBuy;
    }

    public static int getItemBuyCount() {
        return itemBuyCount;
    }

    private void resetItemBuy() {
        itemBuy = new Product[100];
        itemBuyCount = 0;
    }

    // Method to process payment with fixed ID and password authentication
    public boolean processPayment(String userID, Scanner scanner) {
        if (!authenticateFixedUser(scanner)) {
            System.out.println("Authentication failed. Cannot proceed with the payment.");
            return false;
        }
        if (cart == null || cart.getCartItems() == null) {
            System.out.println("Error: Cart is not initialized or is empty.");
            return false;
        }
        if (inventory == null) {
            System.out.println("Error: Inventory is not initialized.");
            return false;
        }
        // Reset itemBuy array before processing a new payment
        resetItemBuy();
        // Calculate total amount
        double totalAmount = order.calculateTotal();
        cart.displayCartItems();
        // Confirm payment
        System.out.print("Do you want to proceed with the payment? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();
        if (!confirmation.equals("yes")) {
            System.out.println("Payment cancelled.");
            return false;
        }
        // Update inventory and store purchased items
        for (Product product : cart.getCartItems()) {
            Product inventoryProduct = inventory.getProductByID(product.getProductID());
            if (inventoryProduct != null) {
                // Check inventory quantity before updating
                if (inventoryProduct.getQuantity() < product.getQuantity()) {
                    System.out.println("Error: Insufficient inventory for product: " + product.getProductID());
                    return false;
                }

                // Reduce inventory quantity
                inventoryProduct.setQuantity(inventoryProduct.getQuantity() - product.getQuantity());

                // Create Inventory object for itemBuy array
                Product boughtItem = new Product(product.getQuantity(), product.getProductID(), product.getProductName(), product.getPrice());

                // Store in itemBuy array, ensure it doesn't exceed length
                if (itemBuyCount < itemBuy.length) {
                    itemBuy[itemBuyCount++] = boughtItem;
                } else {
                    System.out.println("Error: Cannot store more items. Array limit reached.");
                }
            } else {
                System.out.println("Error: Product not found in inventory: " + product.getProductID());
            }
        }
        // Clear the cart
        cart.clearCart();
        this.paymentID = generatePaymentID();
        addOrderToHistory(userID, order);
        Receipt receipt = new Receipt(this);
        receipt.printReceipt();
        return true;
    }

    private void addOrderToHistory(String userID, Order order) {
        if (!orderHistory.containsKey(userID)) {
            orderHistory.put(userID, new ArrayList<>());
        }
        order.setPayment(this);
        orderHistory.get(userID).add(order);
    }

    // Method to display order history for a user
    public static void displayOrderHistory(String userID) {
        if (userID == null || userID.isEmpty()) {
            System.out.println("Error: Invalid user ID.");
            return;
        }
        if (!orderHistory.containsKey(userID) || orderHistory.get(userID).isEmpty()) {
            System.out.println("No orders have been placed yet.");
            return;
        }
        System.out.println("\nOrder History for User " + userID + ":");
        List<Order> orders = orderHistory.get(userID);
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            Payment payment = order.getPayment();
            System.out.printf("Order %d (Payment ID: %s):\n", i + 1, payment.getPaymentID());
            List<Product> orderDetails = order.getOrderDetails();
            System.out.printf("%-10s %-40s %-10s %-10s%n", "Product ID", "Product Name", "Quantity", "Total Price(RM)");
            for (Product product : orderDetails) {
                if (product != null) {
                    System.out.printf("%-10s %-40s %-10d %-10.2f%n",
                            product.getProductID(), product.getProductName(), product.getQuantity(), product.getPrice());
                }
            }
        }
    }

    // Method to authenticate fixed user before processing payment
    private boolean authenticateFixedUser(Scanner scanner) {
        System.out.println("\nPlease authenticate to proceed with payment:");
        System.out.print("Enter your user ID: ");
        String userID = scanner.nextLine();
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        if (userID.equals(ADMIN_ID) && password.equals(ADMIN_PASSWORD)) {
            System.out.println("Authentication successful\n.");
            return true;
        } else {
            System.out.println("Invalid user ID or password. Please try again.");
            return false;
        }
    }

    @Override
    public String toString() {
        return String.format("Payment ID: %s, Total Amount: RM%.2f", paymentID, totalAmount);
    }
}
