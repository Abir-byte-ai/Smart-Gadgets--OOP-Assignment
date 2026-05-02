package assignment;

public class Product {

    private int quantity;
    private String productID;
    private String productName;
    private double price;

    public Product(int quantity, String productID, String productName, double price) {
        this.quantity = quantity;
        this.productID = productID;
        this.productName = productName;
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getProductID() {
        return productID;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("Product ID: %s, Name: %s, Quantity: %d, Price: RM%.2f",
                productID, productName, quantity, price);
    }
}
