public class InvoiceValidated {
    private String partNumber, partDescription;
    private int quantity;
    private double price;

    public InvoiceValidated(String partNumber, String partDescription, int quantity, double price) {
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        setQuantity(quantity);
        setPrice(price);
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative: " + quantity);
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative: " + price);
        this.price = price;
    }

    public double getInvoiceAmount() { return quantity * price; }

    public static void main(String[] args) {
        try {
            InvoiceValidated inv = new InvoiceValidated("P1", "Wrench", -3, 12.5);
            System.out.println("Total: " + inv.getInvoiceAmount());
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid invoice: " + e.getMessage());
        }
    }
}
