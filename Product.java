public class Product extends ProductBase {

    public Product(String name, double price, int quantity)
            throws InvalidInputException {
        super(name, price, quantity);
    }

    // COMPUTATION: price * quantity
    @Override
    public double computeTotal() {
        return getPrice() * getQuantity();
    }

    // receipt
    @Override
    public void displayInfo() {
        System.out.printf("  %-22s  x%-3d  @ P%-7.2f  P%.2f%n",
            getName(), getQuantity(), getPrice(), computeTotal());
    }
}
