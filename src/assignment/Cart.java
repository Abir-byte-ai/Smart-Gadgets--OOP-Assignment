package assignment;

import java.util.Scanner;

public class Cart {

    private Product[] cartItems;  // Array to store products in the cart
    private int size;             // Current number of products in the cart
    private int capacity;         // Maximum capacity of the cart array

    // Constructor
    public Cart() {
        capacity = 5; // Initial capacity for the cart
        cartItems = new Product[capacity]; // Initialize array
        size = 0; // No items in the cart initially
    }
    // Method to add a product to the cart

    public void addProductToCart(Product product, Inventory inventory) {
        // Check if the product is already in the cart
        for (int i = 0; i < size; i++) {
            if (cartItems[i].getProductID().equalsIgnoreCase(product.getProductID())) {
                // If product already exists, check total quantity against inventory
                if (cartItems[i].getQuantity() + product.getQuantity() > inventory.getProductQuantity(product.getProductID())) {
                    System.out.println("Cannot add more of " + product.getProductName() + " than available in stock.");
                    return;
                }
                // Update its quantity
                cartItems[i].setQuantity(cartItems[i].getQuantity() + product.getQuantity());
                System.out.println("Updated quantity for product: " + product.getProductName()
                        + " (" + cartItems[i].getQuantity() + ")");
                return;
            }
        }
        // If the product is not in the cart, check quantity against inventory
        if (product.getQuantity() > inventory.getProductQuantity(product.getProductID())) {
            System.out.println("Cannot add more of " + product.getProductName() + " than available in stock.");
            return;
        }
        // If the product is not in the cart and quantity is valid, add it
        if (size == capacity) {  // Check if the cart is full
            resizeCart(); // Resize the cart array if full
        }
        cartItems[size++] = product; // Add product and increase size
        System.out.println("Product added to the cart: " + product.getProductName()
                + " (" + product.getQuantity() + ")");
    }
    // Resize the cart array when it's full

    private void resizeCart() {
        capacity *= 2; // Double the capacity
        Product[] newCart = new Product[capacity]; // Create a new larger array

        // Copy old cart items to the new array
        for (int i = 0; i < size; i++) {
            newCart[i] = cartItems[i];
        }

        cartItems = newCart; // Replace old array with the new one
    }
    // Display the products in the cart

    public void displayCartItems() {
        if (size == 0) {
            System.out.println("Cart is empty.");
        } else {
            System.out.printf("%-10s %-40s %-10s %-10s%n", "Product ID", "Product Name", "Quantity", "Price");
            double total = 0;
            for (int i = 0; i < size; i++) {
                System.out.printf("%-10s %-40s %-10d %-10.2f%n",
                        cartItems[i].getProductID(),
                        cartItems[i].getProductName(),
                        cartItems[i].getQuantity(),
                        cartItems[i].getPrice());
                total += cartItems[i].getPrice() * cartItems[i].getQuantity(); // Calculate total
            }
            System.out.printf("%nTotal amount to paid: RM%.2f%n\n", total); // Print total amount
        }
    }
    // Remove all products from the cart

    public void clearCart() {
        size = 0; // Reset the size to zero
        System.out.println("Cart has been cleared.");
    }
    // Remove a product from the cart by its ID

    public void removeProductFromCart(Scanner scanner) {
        System.out.print("Enter the product ID to delete: ");
        String productID = scanner.nextLine().toUpperCase();
        int indexToRemove = -1; // Index of the product to remove
        // Find the product in the cart by its ID
        for (int i = 0; i < size; i++) {
            if (cartItems[i].getProductID().equalsIgnoreCase(productID)) {
                indexToRemove = i;
                break;
            }
        }
        if (indexToRemove != -1) {
            // Shift the remaining elements to the left to remove the product
            for (int i = indexToRemove; i < size - 1; i++) {
                cartItems[i] = cartItems[i + 1];
            }
            cartItems[size - 1] = null; // Clear the last position
            size--; // Reduce the size of the cart
            System.out.println("Product removed from the cart.");
        } else {
            System.out.println("Product not found in the cart.");
        }
    }
    // Get the current items in the cart (returns the array up to the current size)

    protected Product[] getCartItems() {
        Product[] itemsInCart = new Product[size]; // Create a new array to return
        for (int i = 0; i < size; i++) {
            itemsInCart[i] = cartItems[i]; // Copy the current cart items
        }
        return itemsInCart;
    }
    // Calculate the total amount of items in the cart

    public double getTotalAmount() {
        double total = 0;
        for (int i = 0; i < size; i++) {
            if (cartItems[i] != null) { // Check for null values
                total += cartItems[i].getPrice() * cartItems[i].getQuantity();
            }
        }
        return total;
    }
    // Change the quantity of a product in the cart

    public void changeQuantity(Scanner scanner) {
        System.out.print("Enter the product ID to change quantity: ");
        String productID = scanner.nextLine().toUpperCase();
        System.out.print("Enter the new quantity: ");
        int newQuantity = validInt(scanner);
        scanner.nextLine();
        for (int i = 0; i < size; i++) {
            if (cartItems[i].getProductID().equalsIgnoreCase(productID)) {
                cartItems[i].setQuantity(newQuantity);
                System.out.println("Quantity updated for product: " + cartItems[i].getProductName());
                return;
            }
        }
        System.out.println("Product not found in the cart.");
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

    @Override
    public String toString() {
        StringBuilder items = new StringBuilder();
        for (int i = 0; i < size; i++) {
            items.append(cartItems[i].toString()).append("\n");
        }
        return String.format("Cart Items:\n%s", items.toString());
    }
}
