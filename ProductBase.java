public abstract class ProductBase {

    private String name;
    private double price;
    private int quantity;
    
    public ProductBase(String name, double price, int quantity)
            
            throws InvalidInputException {
        
        if (price <= 0)    
            throw new InvalidInputException("Price must be greater than zero.");
        
        if (quantity <= 0) 
            throw new InvalidInputException("Quantity must be greater than zero.");
        
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { 
        return name; 
    }

    public double getPrice() {
        return price; 
    }
    
    public int getQuantity() { 
        return quantity; 
    }

    public void setQuantity(int quantity) throws InvalidInputException {
        if (quantity <= 0) 
            throw new InvalidInputException("Quantity must be greater than zero.");
        
        this.quantity = quantity;
    }

    public abstract double computeTotal();
    public abstract void displayInfo();
}
