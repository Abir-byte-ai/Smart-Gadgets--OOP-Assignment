package assignment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Order {

    private Payment payment;
    private Cart cart;
    private Inventory inventory = new Inventory();
    private String orderID;
    private static int orderCounter = 1;
    private List<Product> orderDetails;

    public Order(List<Product> orderDetails) {
        this.orderDetails = orderDetails;
    }

    public List<Product> getOrderDetails() {
        return orderDetails;
    }

    // Constructor to generate an Order ID
    public Order(Cart cart, Inventory inventory) {
        this.cart = cart;
        this.inventory = inventory;
        this.orderDetails = new ArrayList<>(Arrays.asList(cart.getCartItems()));
        orderID = generateOrderID();
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public Payment getPayment() {
        return payment;
    }

    public double calculateTotal() {
        return cart.getTotalAmount(); // Assuming Cart class has a getTotalAmount() method
    }

    public Product[] getCartItems() {
        return orderDetails.toArray(new Product[0]);
    }

    // Method to generate a unique order ID
    private String generateOrderID() {
        return "ORD" + (orderCounter++);
    }

    // Place the order
    public void placeOrder() {
        Scanner scanner = new Scanner(System.in);
        inventory.displayInventory(); // Display available products from inventory
        String productID; // Declare outside the loop to use it later

        while (true) {
            System.out.print("\nEnter the product ID to add to the cart (or type 'done' to finish): ");
            productID = scanner.nextLine();

            if (productID.equalsIgnoreCase("done")) {
                break; // Exit the loop if the user is done adding items
            }

            Product product = inventory.getProductByID(productID);
            if (product != null) {
                System.out.print("Enter quantity: ");
                int quantity = validInt(scanner);

                // Check if the requested quantity is available
                if (quantity <= product.getQuantity()) {
                    Product productToAdd = new Product(quantity, product.getProductID(), product.getProductName(), product.getPrice());
                    cart.addProductToCart(productToAdd, inventory);
                } else {
                    System.out.println("Sorry, only " + product.getQuantity() + " units available.");
                }
            } else {
                System.out.println("Product not found. Please enter a valid product ID.");
            }
        }
    }

    // Cancel the order
    public void cancelOrder() {
        cart.clearCart();
        System.out.println("Order with ID " + orderID + " has been canceled.");
    }

    // Show order details
    public void orderDetails() {
        System.out.println("Order ID: " + orderID);
        System.out.println("Products in the cart:");
        cart.displayCartItems();
    }

    // Calculate the total amount of products in the cart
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

    @Override
    public String toString() {
        StringBuilder details = new StringBuilder();
        for (Product product : orderDetails) {
            details.append(product.toString()).append("\n");
        }
        return String.format("Order ID: %s\nProducts:\n%s", orderID, details.toString());
    }
}
