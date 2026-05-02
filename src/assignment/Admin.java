package assignment;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Admin extends User implements UserAction {

    private String adminID;
    private String adminPassword;
    private String adminName;

    public Admin(String userID, String username, String password, 
            String userEmail, String address, String contactNo, String adminID,
            String adminPassword, String adminName) {
        super(username, password, userEmail, address, contactNo);
        this.adminID = adminID;
        this.adminPassword = adminPassword;
        this.adminName = adminName;
    }

    public Admin() {
        this.adminID = "admin";
        this.adminPassword = "admin";
        this.adminName = "Admin";
    }

    public void adminLogin(Scanner scanner) {
        boolean authentication = false;
        do {
            System.out.print("Enter admin ID: ");
            String inputAdminID = scanner.nextLine();
            System.out.print("Enter admin password: ");
            String inputAdminPassword = scanner.nextLine();

            if (this.adminID.equals(inputAdminID) && this.adminPassword.equals(inputAdminPassword)) {
                System.out.println("Admin login successful!\n");
                authentication = true;
            } else {
                System.out.println("Invalid admin ID or password.");
            }
        } while (!authentication);

    }

    public void salesReport() {
        // Check if there are any orders in the history
        Map<String, List<Order>> orderHistory = Payment.getOrderHistory();
        if (orderHistory.isEmpty()) {
            System.out.println("No sales have been completed yet.");
            return;
        }

        // Maps to aggregate the sales data
        Map<String, Integer> productQuantities = new HashMap<>();
        Map<String, Double> productSales = new HashMap<>();
        Map<String, String> productNames = new HashMap<>();

        // Iterate through all orders in the order history
        for (List<Order> orders : orderHistory.values()) {
            for (Order order : orders) {
                List<Product> purchasedProducts = order.getOrderDetails();
                for (Product product : purchasedProducts) {
                    String productID = product.getProductID();
                    String productName = product.getProductName();
                    int quantity = product.getQuantity();
                    double totalSale = product.getPrice() * quantity;

                    // Update product name (only if not already in the map)
                    productNames.putIfAbsent(productID, productName);

                    // Update the total quantity and sales
                    productQuantities.put(productID, productQuantities.getOrDefault(productID, 0) + quantity);
                    productSales.put(productID, productSales.getOrDefault(productID, 0.0) + totalSale);
                }
            }
        }

        // Display the sales report
        System.out.println("============================ PRODUCT SALES REPORT ============================");
        System.out.printf("%-10s %-40s %-10s %-10s%n", "Product ID", "Product Name", "Quantity", "Total Sales(RM)");
        for (String productID : productQuantities.keySet()) {
            String productName = productNames.get(productID);
            int quantity = productQuantities.get(productID);
            double totalSale = productSales.get(productID);
            System.out.printf("%-10s %-40s %-10d %-10.2f%n\n", productID, productName, quantity, totalSale);
        }
        System.out.println("==============================================================================");
    }

    // Helper method to find the index of a product in the tracking arrays
    private int findProductIndex(String productID, String[] productIDs, int count) {
        for (int i = 0; i < count; i++) {
            if (productIDs[i].equalsIgnoreCase(productID)) {
                return i;
            }
        }
        return -1;
    }

    public void deleteProduct(Scanner scanner, Inventory inventory) {
        inventory.displayInventory();
        System.out.print("Enter the product ID to delete: ");
        String productID = scanner.nextLine();

        // Attempt to find and delete the product from inventory
        boolean success = inventory.removeProductByID(productID); // Assume removeProductByID is a method in Inventory

        if (success) {
            System.out.println("Product with ID " + productID + " has been deleted.");
        } else {
            System.out.println("Product with ID " + productID + " not found.");
        }
    }

    public void displayAllUserOrderHistory() {
        Map<String, List<Order>> orderHistory = Payment.getOrderHistory();

        if (orderHistory.isEmpty()) {
            System.out.println("No orders have been placed yet.");
            return;
        }

        System.out.println("\nOrder History for All Users:");
        for (Map.Entry<String, List<Order>> entry : orderHistory.entrySet()) {
            String userID = entry.getKey();
            List<Order> orders = entry.getValue();

            System.out.println("\nOrder History for User " + userID + ":");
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
    }

    @Override
    public String toString() {
        return " Welcome "+adminName  ;
    }
}
