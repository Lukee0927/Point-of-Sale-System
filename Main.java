import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static Cart cart = new Cart();

    private static ProductBase[] catalog;

    private static void buildCatalog() {
        try {
            catalog = new ProductBase[] {
                // regular products
                new Product("Mineral Water", 15.00, 1),
                new Product("White Bread", 55.00, 1),
                new Product("Eggs (1 dozen)", 90.00, 1),
                new Product("Instant Noodles", 12.00, 1),
                new Product("Canned Sardines", 28.00, 1),

                // discounted products
                new DiscountedProduct("Whole Milk 1L", 75.00, 1, 10),   
                new DiscountedProduct("Orange Juice 1L", 89.00, 1, 15),   
                new DiscountedProduct("Laundry Detergent", 120.00, 1, 20),  
                new DiscountedProduct("Shampoo 200ml", 95.00, 1, 10),   
                new DiscountedProduct("Chocolate Bar", 45.00, 1, 25),   
            };
        } catch (InvalidInputException e) {
            System.out.println("Catalog error: " + e.getMessage());
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {
        buildCatalog();

        System.out.println("\n============================================");
        System.out.println("WELCOME TO THE GROCERY STORE CHECKOUT SYSTEM");
        System.out.println("============================================\n");

        boolean running = true;

        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": showCatalog(); break;
                case "2": addToCart(); break;
                case "3": viewCart(); break;
                case "4": checkout(); break;
                case "5":
                    running = false;
                    System.out.println("\n  Goodbye!\n");
                    break;
                default:
                    System.out.println("  Invalid choice. Enter 1-5.\n");
            }
        }
        sc.close();
    }

    // Prints main menu
    private static void printMenu() {
        System.out.println("\n  -------- MENU --------");
        System.out.println("  [1] View Products");
        System.out.println("  [2] Add Item to Cart");
        System.out.println("  [3] View Cart");
        System.out.println("  [4] Checkout");
        System.out.println("  [5] Exit");
        System.out.print("  Choice: ");
    }

    // Shows the products
    private static void showCatalog() {
        System.out.println("\n  ======== AVAILABLE PRODUCTS ========");
        System.out.printf("  %-4s %-22s %10s  %s%n", "No.", "Product", "Price", "Status");
        System.out.println("  -------------------------------------------------------");

        for (int i = 0; i < catalog.length; i++) {
            ProductBase p = catalog[i];

            if (p instanceof DiscountedProduct) {
                DiscountedProduct dp = (DiscountedProduct) p;
                System.out.printf("  %-4d %-22s  P%7.2f  [ON SALE %.0f%% OFF]%n",
                    i + 1, dp.getName(), dp.getPrice(), dp.getDiscountPercent());
            } else {
                System.out.printf("  %-4d %-22s  P%7.2f%n",
                    i + 1, p.getName(), p.getPrice());
            }
        }
        System.out.println("  =======================================================");
    }

    // Add products on your cart
    private static void addToCart() {
        showCatalog();

        try {
            System.out.print("\n  Enter product number: ");
            int choice = Integer.parseInt(sc.nextLine().trim());

            if (choice < 1 || choice > catalog.length) {
                throw new InvalidInputException(
                    "Please choose a number between 1 and " + catalog.length + ".");
            }

            System.out.print("  Enter quantity      : ");
            int qty = Integer.parseInt(sc.nextLine().trim());

            if (qty <= 0) {
                throw new InvalidInputException("Quantity must be greater than zero.");
            }

            ProductBase template = catalog[choice - 1];

            ProductBase ordered;
            
            if (template instanceof DiscountedProduct) {
                DiscountedProduct dp = (DiscountedProduct) template;
                ordered = new DiscountedProduct(
                    dp.getName(), dp.getPrice(), qty, dp.getDiscountPercent());
            } else {
                ordered = new Product(template.getName(), template.getPrice(), qty);
            }

            cart.addItem(ordered);
            System.out.printf("  Added %dx %s to cart.%n", qty, template.getName());

        } catch (InvalidInputException e) {
            System.out.println("  Input error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("  Error: Please enter a valid number.");
        }
    }

    // View current cart
    private static void viewCart() {
        System.out.println("\n  ======== YOUR CART ========");
        cart.displayCart();
    }

    // Checkout
    private static void checkout() {
        if (cart.isEmpty()) {
            System.out.println("  Your cart is empty. Add items first.");
            return;
        }
        cart.printReceipt();
    }
}
