package assignment;

public class Receipt {

    private Payment payment;

    public Receipt(Payment payment) {
        this.payment = payment;
    }

    public void printReceipt() {
        System.out.println("\nRECEIPT");
        System.out.println("----------------------------");
        System.out.println("Payment ID: " + payment.getPaymentID());
        System.out.println("Items Purchased:");
        double totalAmount = 0.0;
        System.out.printf("%-10s %-40s %-10s %-10s%n", "Product ID", "Product Name", "Quantity", "Price(RM)");
        for (int i = 0; i < Payment.getItemBuyCount(); i++) {
            Product product = Payment.getItemBuy()[i];
            if (product != null) {
                System.out.printf("%-10s %-40s %-10d %-10.2f%n",
                        product.getProductID(),
                        product.getProductName(),
                        product.getQuantity(),
                        product.getPrice());
                totalAmount += product.getPrice() * product.getQuantity();
            }
        }
        System.out.println("----------------------------");
        System.out.printf("Total Amount: RM%.2f\n", totalAmount);
        System.out.println("Thank you for shopping with us!");
    }

    @Override
    public String toString() {
        return String.format("Receipt: %s", payment.toString());
    }
}
