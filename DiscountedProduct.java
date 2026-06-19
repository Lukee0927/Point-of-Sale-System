public class DiscountedProduct extends Product {

    private double discountPercent;  

    public DiscountedProduct(String name, double price, int quantity, double discountPercent)
            
            throws InvalidInputException {
        
        super(name, price, quantity);
        
        if (discountPercent < 0 || discountPercent > 100)
            throw new InvalidInputException("Discount must be between 0 and 100.");
        this.discountPercent = discountPercent;
    }

    public double getDiscountPercent() { 
        return discountPercent; 
    }

    @Override
    public double computeTotal() {
        
        double subtotal = getPrice() * getQuantity();
        
        return subtotal - (subtotal * (discountPercent / 100.0));
    }

    @Override
    public void displayInfo() {
        
        double subtotal = getPrice() * getQuantity();
        double discountAmount = subtotal - computeTotal();
        
        System.out.printf("  %-22s  x%-3d  @ P%-7.2f  P%.2f%n",
            getName(), getQuantity(), getPrice(), subtotal);
            
        System.out.printf("    [ON SALE %.0f%% OFF] -P%.2f  =>  P%.2f%n",
            discountPercent, discountAmount, computeTotal());
    }
}
