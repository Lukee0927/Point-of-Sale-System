import java.util.ArrayList;

public class Cart {

    private ArrayList<ProductBase> items = new ArrayList<>();

    public void addItem(ProductBase product) {
        items.add(product);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void displayCart() {
        if (isEmpty()) {
            System.out.println("  (Your cart is empty)");
            return;
        }

        System.out.println("  ------------------------------------------------");
        for (ProductBase item : items) {
            item.displayInfo();          
        }

        System.out.println("  ------------------------------------------------");
        System.out.printf("  Running Total: P%.2f%n", getGrandTotal());
    }

    public double getGrandTotal() {
        
        double total = 0;
        
        for (ProductBase item : items) {
            total += item.computeTotal(); 
        }

        return total;
    }

    public void printReceipt() {
        System.out.println("\n  ================================================");
        System.out.println("  =             OFFICIAL RECEIPT                 =");
        System.out.println("  ================================================\n\n");

        for (ProductBase item : items) {
            item.displayInfo();
        }

        System.out.println("\n\n  ================================================");
        System.out.printf ("  =  GRAND TOTAL:                 P%10.2f    =%n", getGrandTotal());
        System.out.println("  ================================================");
        System.out.println("  =           Thank you for shopping!            =");
        System.out.println("  ================================================\n");

        items.clear();
        System.out.println("  (Cart cleared - ready for next transaction.)");
    }
}
