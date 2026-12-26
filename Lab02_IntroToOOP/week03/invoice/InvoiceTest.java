package week03.invoice;

public class InvoiceTest {
    public static void main(String[] args) {
        Invoice inv1 = new Invoice("P-101", "Hammer", 3, 14.50);
        Invoice inv2 = new Invoice("P-202", "Nails", -5, -2.00);
        System.out.println(inv1.getPartDescription() + " total: " + inv1.getInvoiceAmount());
        System.out.println(inv2.getPartDescription() + " total: " + inv2.getInvoiceAmount());
    }
}
