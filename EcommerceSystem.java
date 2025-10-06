import java.util.*;

public class EcommerceSystem {
    private static final List<Product> productCatalog = new ArrayList<>();
    private static Customer currentCustomer;
    private static final String VALID_COUPON = "SAVE10";

    private static void initializeProducts() {
    
    productCatalog.add(new Product(1, "Aquaglow Sunscreen", 399.00, "Sunscreen", 50));
    productCatalog.add(new Product(2, "SunGuard SPF 50", 420.00, "Sunscreen", 45));
    productCatalog.add(new Product(3, "UVShield Matte Sunscreen", 380.00, "Sunscreen", 60));
    productCatalog.add(new Product(4, "RadiantGlow Sunscreen", 450.00, "Sunscreen", 40));


    productCatalog.add(new Product(5, "HydraMoist Cream", 349.00, "Moisturiser", 55));
    productCatalog.add(new Product(6, "VitaminC Moisturiser", 399.00, "Moisturiser", 50));
    productCatalog.add(new Product(7, "AloeHydra Moisturiser", 320.00, "Moisturiser", 65));
    productCatalog.add(new Product(8, "NightRepair Moisturiser", 449.00, "Moisturiser", 40));

    productCatalog.add(new Product(9, "GlowClean Facewash", 299.00, "Cleanser", 70));
    productCatalog.add(new Product(10, "Charcoal Cleanser", 250.00, "Cleanser", 80));
    productCatalog.add(new Product(11, "NeemPurify Cleanser", 220.00, "Cleanser", 75));
    productCatalog.add(new Product(12, "GentleFoam Cleanser", 280.00, "Cleanser", 60));

    productCatalog.add(new Product(13, "FreshToner", 279.00, "Toner", 65));
    productCatalog.add(new Product(14, "RoseGlow Toner", 299.00, "Toner", 55));
    productCatalog.add(new Product(15, "CucumberCool Toner", 310.00, "Toner", 50));
    productCatalog.add(new Product(16, "PoreTight Toner", 330.00, "Toner", 45));

    productCatalog.add(new Product(17, "Radiance Serum", 499.00, "Serum", 40));
    productCatalog.add(new Product(18, "HydraBoost Serum", 599.00, "Serum", 35));
    productCatalog.add(new Product(19, "VitaminC Serum", 549.00, "Serum", 30));
    productCatalog.add(new Product(20, "AntiAgeing Serum", 620.00, "Serum", 25));

    productCatalog.add(new Product(21, "BrightEye Cream", 360.00, "Eye Cream", 45));
    productCatalog.add(new Product(22, "Retinol Eye Gel", 490.00, "Eye Cream", 35));
    productCatalog.add(new Product(23, "Depuff Eye Serum", 310.00, "Eye Cream", 50));
    productCatalog.add(new Product(24, "AntiDarkCircle Cream", 410.00, "Eye Cream", 40));

    productCatalog.add(new Product(25, "ClayDetox Mask", 250.00, "Face Mask", 60));
    productCatalog.add(new Product(26, "Hydrating Sheet Mask (5pc)", 350.00, "Face Mask", 55));
    productCatalog.add(new Product(27, "Overnight Repair Mask", 380.00, "Face Mask", 45));
    productCatalog.add(new Product(28, "AcneSpot Treatment", 199.00, "Face Mask", 70));

    productCatalog.add(new Product(29, "CocoButter Lotion", 220.00, "Body Lotion", 80));
    productCatalog.add(new Product(30, "DeepNourish Lotion", 280.00, "Body Lotion", 75));
    productCatalog.add(new Product(31, "AloeFresh Body Gel", 180.00, "Body Lotion", 90));
    productCatalog.add(new Product(32, "SheaMoist Body Cream", 300.00, "Body Lotion", 65));

    productCatalog.add(new Product(33, "Peppermint Body Wash", 199.00, "Body Wash", 85));
    productCatalog.add(new Product(34, "Lavender Body Wash", 210.00, "Body Wash", 80));
    productCatalog.add(new Product(35, "CitrusBlast Body Wash", 185.00, "Body Wash", 95));
    productCatalog.add(new Product(36, "Sandalwood Body Wash", 240.00, "Body Wash", 70));

    productCatalog.add(new Product(37, "Hydrating Lip Balm (SPF)", 150.00, "Lip Care", 100));
    productCatalog.add(new Product(38, "Tinted Lip Butter", 180.00, "Lip Care", 90));
    productCatalog.add(new Product(39, "NightRepair Lip Mask", 220.00, "Lip Care", 75));
    productCatalog.add(new Product(40, "Lip Scrub", 140.00, "Lip Care", 80));

    productCatalog.add(new Product(41, "VolumeBoost Shampoo", 350.00, "Hair Care", 60));
    productCatalog.add(new Product(42, "AntiDandruff Shampoo", 320.00, "Hair Care", 55));
    productCatalog.add(new Product(43, "ColorProtect Shampoo", 380.00, "Hair Care", 50));
    productCatalog.add(new Product(44, "SmoothSilk Conditioner", 360.00, "Hair Care", 60));
    productCatalog.add(new Product(45, "DeepMoisture Conditioner", 390.00, "Hair Care", 55));
    productCatalog.add(new Product(46, "FrizzControl Conditioner", 340.00, "Hair Care", 50));
    productCatalog.add(new Product(47, "ArganHair Oil (100ml)", 450.00, "Hair Care", 40));
    productCatalog.add(new Product(48, "HeatProtectant Spray", 290.00, "Hair Care", 65));
    productCatalog.add(new Product(49, "ScalpTreatment Oil", 310.00, "Hair Care", 50));
    productCatalog.add(new Product(50, "KeratinHair Serum", 420.00, "Hair Care", 45));
}


    private static void addProductToCart(Scanner sc) {
        System.out.println("\nAvailable Products");
        for (int i = 0; i < productCatalog.size(); i++) {
            Product p = productCatalog.get(i);
            System.out.printf("%d. %s | $%.2f | Stock: %d%n", i, p.getName(), p.getPrice(), p.getStockQuantity());
        }
        System.out.print("Enter product number: ");
        int productId = sc.nextInt();
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        if (productId < 0 || productId >= productCatalog.size()) {
            System.out.println("Invalid product!");
            return;
        }
        currentCustomer.getCurrentCart().addItem(productCatalog.get(productId), quantity);
    }

    private static void removeProductFromCart(Scanner sc) {
    System.out.print("Enter product number to remove: ");
    int productIndex = sc.nextInt();
    sc.nextLine(); 
    currentCustomer.getCurrentCart().removeItem(productIndex);
}

    private static void updateQuantity(Scanner sc){
        ShoppingCart cart = currentCustomer.getCurrentCart();
        List<CartItem> items = cart.getItems();
        if(items.isEmpty()){
            System.out.println("Cart Empty");
            return;
        }
        System.out.println("\nCart items");
        for(int i=0;i<items.size();i++){
            CartItem item = items.get(i);
            System.out.printf("%d\n",i+1);
            System.out.printf("Name:%s",item.getProduct().getName());
            System.out.printf("Quantity:%d\n",item.getQuantity());
            System.out.printf("Price: %.2f\n",item.getProduct().getPrice());
        }

        System.out.print("Enter Product ID to update quantity: ");
        int productId = sc.nextInt();
        System.out.print("Enter new quantity: ");
        int quantity = sc.nextInt();
        CartItem item = items.get(productId-1);
        if(quantity <=0){
            cart.removeItem(productId);
        }
        else{
            item.setQuantity(quantity);
            item.calculateItemTotal();
            cart.calculateTotal();
            System.out.printf("Updated Quantity %d\n",quantity);
        }

    }

    private static void applyCoupon(Scanner sc) {
        System.out.print("Enter coupon code: ");
        String code = sc.next();
        if (VALID_COUPON.equalsIgnoreCase(code)) {
            currentCustomer.getCurrentCart().applyCoupon(code);
            System.out.println("Coupon applied successfully!");
        } 
        
        else {
            System.out.println("Invalid coupon!");
        }
    }

    public static void applyDiscount(Scanner sc){
        ShoppingCart cart = currentCustomer.getCurrentCart();
        List<CartItem> item = cart.getItems();
        // if(item.getProduct().getPrice() > 1000){
        System.out.println("Enter Discount");
        int discountCode = sc.nextInt();
        currentCustomer.getCurrentCart().applyDiscount(discountCode);
        System.out.println("Discount applied");
    // }
}

    private static void displayCartSummary() {
        ShoppingCart cart = currentCustomer.getCurrentCart();
        System.out.println("\nCart Summary");
        for (CartItem item : cart.getItems()) {
            item.displayy();

        }
        cart.calculateTotal();
        // Product p = new Product();
        // p.display();
    }

    private static void checkoutOrder() {
        if (currentCustomer.placeOrder()) {
            System.out.println("Order placed successfully!");
        } else {
            System.out.println("Checkout failed.");
        }
    }
    

  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        initializeProducts();
        currentCustomer = new Customer("Pavi", "pavi@gmail.com", "XXX");
        DigitalProduct book = new DigitalProduct(50,"It ends with  us " , 299.00,"Book", 50,5);
        book.display();
        System.out.printf("\nShipping:$%.2f\n",book.calculateShipping());

        PhysicalProduct  skincare = new PhysicalProduct(51,"Ponds Moisturizer", 200, "Moisturizer", 50, 0.5,"20x15x5cm");
        skincare.display();
        System.out.printf("\nShipping:$%.2f\n ", skincare.calculateShipping());


        int choice = -1;
        while (choice != 0) {
            System.out.println("\nShopping Cart Menu");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Quantity");
            System.out.println("4. Apply Coupon");
            System.out.println("5. Apply Discount");
            System.out.println("6. Display Cart Summary");
            System.out.println("7. Checkout");
            System.out.println("0. Exit");
            System.out.print("Enter choice:");
            choice = sc.nextInt();

            switch (choice) {
                case 0:
                    System.out.println("Thank you for shopping!");
                    break;
                case 1:
                    addProductToCart(sc);
                    break;
                case 2:
                    removeProductFromCart(sc);
                    break;
                case 3:
                    updateQuantity(sc);
                    break;
                case 4:
                    applyCoupon(sc);
                    break;
                case 5:
                applyDiscount(sc);
                break;
                
                case 6:
                    displayCartSummary();
                    break;
                    
                case 7:
                    checkoutOrder();
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

    }
}
