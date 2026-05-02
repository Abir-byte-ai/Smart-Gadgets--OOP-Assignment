package assignment;
import java.util.Scanner;
public class Inventory {
    private Product[] products; // Array to store products
    private int size;           // Current number of products
    private int capacity;       // Maximum capacity of the array
    private int nextProductID;
    private Product product;
    // Constructor
    public Inventory() {
        capacity = 5; // Initial capacity
        products = new Product[capacity];
        size = 0;     // No products initially
        nextProductID = 1;
        loadDefaultInventory();
    }
    // Load default inventory with initial set of products
    private void loadDefaultInventory() {
        addProduct(new Product(50, generateProductID(), "Leobog K81 Pro", 500.00));
        addProduct(new Product(120, generateProductID(), "Logitech G-PRO", 659.00));
        addProduct(new Product(75, generateProductID(), "Logitech G-304", 159.99));
        addProduct(new Product(200, generateProductID(), "LG UltraGear", 750.99));
        addProduct(new Product(60, generateProductID(), "Razer Mousepad", 90.00));
        addProduct(new Product(60, generateProductID(), "AJAZZ 199", 190.00));
        addProduct(new Product(60, generateProductID(), "Logitech K270", 390.00));
        addProduct(new Product(60, generateProductID(), "DELL WIRELESS KEYBOARD", 490.00));
        addProduct(new Product(60, generateProductID(), "LOGITECH G213", 690.00));
        addProduct(new Product(60, generateProductID(), "Razer BLACKWIDOW 2019", 890.00));
    }
    private String generateProductID() {
        return "P" + String.format("%03d", nextProductID++); // Format ID as P001, P002, etc.
    }
    // Method to resize the array if it reaches capacity
    private void resizeArray() {
        capacity *= 2; // Double the capacity
        Product[] newArray = new Product[capacity]; // Create a new larger array

        // Copy old elements to the new array
        for (int i = 0; i < size; i++) {
            newArray[i] = products[i];
        }
        products = newArray; // Replace the old array with the new one
    }
    // Method to add a product to the array
    private void addProduct(Product product) {
        if (size == capacity) {
            resizeArray(); // Resize array when full
        }
        products[size++] = product; // Add product and increase the size
    }
    // Display the inventory
    public void displayInventory() {
        System.out.printf("%-10s %-40s %-10s %-10s%n", "Product ID", "Product Name", "Quantity", "Price(RM)");
        for (int i = 0; i < size; i++) {
            System.out.printf("%-10s %-40s %-10d %-10.2f%n",
                    products[i].getProductID(),
                    products[i].getProductName(),
                    products[i].getQuantity(),
                    products[i].getPrice());
        }
    }
    public Product getProductByID(String productID) {
        for (int i = 0; i < size; i++) {
            if (products[i].getProductID().equalsIgnoreCase(productID)) {
                return products[i];
            }
        }
        return null;
    }
    public int getProductQuantity(String productID) {
        Product product = getProductByID(productID);
        return product != null ? product.getQuantity() : 0;
    }
    // Update the inventory
    public void updateInventory() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Product ID to update: ");
        String productID = scanner.nextLine();
        Product product = getProductByID(productID);
        if (product != null) {
            System.out.print("Enter new quantity: ");
            int newQuantity = validInt(scanner);
            System.out.print("Enter new price: ");
            double newPrice = validDouble(scanner);

            // Updating the product details
            product.setQuantity(newQuantity);
            product.setPrice(newPrice);
            System.out.println("Product updated successfully.");
        } else {
            System.out.println("Product not found with ID: " + productID);
        }
        displayInventory();
    }
    public void updateProductQuantity(Product product, int newQuantity) {
        for (int i = 0; i < size; i++) {
            if (products[i].getProductID().equals(product.getProductID())) {
                products[i].setQuantity(newQuantity);
                break;
            }
        }
    }
    // Add a new product to the inventory
    public void addInventory() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Product Name: ");
        String productName = scanner.nextLine();
        // Check if the product already exists by name (assuming no two products have the same name)
        for (int i = 0; i < size; i++) {
            if (products[i].getProductName().equalsIgnoreCase(productName)) {
                System.out.println("Product with this name already exists.");
                return;
            }
        }
        System.out.print("Enter Quantity: ");
        int quantity = validInt(scanner);
        System.out.print("Enter Price: RM");
        double price = validDouble(scanner);
        // Add the new product to the inventory
        addProduct(new Product(quantity, generateProductID(), productName, price));
        System.out.println("Product added successfully.");
        displayInventory();
    }
    public boolean removeProductByID(String productID) {
        for (int i = 0; i < size; i++) {
            if (products[i].getProductID().equalsIgnoreCase(productID)) {
                // Shift products to the left to remove the product
                for (int j = i; j < size - 1; j++) {
                    products[j] = products[j + 1];
                }
                products[size - 1] = null; // Clear last position
                size--; // Decrease the size of the inventory
                return true; // Indicate success
            }
        }
        return false; // Product not found
    }
    public int validInt(Scanner scanner) {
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
    public double validDouble(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextDouble(); // Try to read a double
            } catch (java.util.InputMismatchException e) {
                System.out.println("Please enter a valid number."); // Error message
                scanner.next(); // Clear the invalid input
            } finally {
                scanner.nextLine(); // Consume newline character
            }
        }
    }
}