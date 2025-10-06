// import java.util.*;
// public class Shopping {

//     private static final int TOTAL_PRODUCTS = 50;
    
//     private static String[] productNames = new String[TOTAL_PRODUCTS];
//     private static double[] productPrices = new double[TOTAL_PRODUCTS];
//     private static String[] productCategories = new String[TOTAL_PRODUCTS];
//     private  static int[] productInventory = new int [TOTAL_PRODUCTS];
//     private static int[] productSalesCount = new int[TOTAL_PRODUCTS];
    
//     // private int[] cartItems = new int[totalProducts];
//     // private int[] cartQuantities = new int[totalProducts];
//     private static ArrayList<Integer> cartProductId = new ArrayList<>();
//     private static ArrayList<Integer> cartQuantities = new ArrayList<>();
// private static double cartSubtotal = 0.0;


// private static double discount = 0.0;
// private static double shippingCost = 0.0;
// private static final double FREE_SHIPPING_THRESHOLD = 500.00;
// private static final String VALID_COUPON = "Save10";


//     private static void productsCatalog(){


// productNames[0] = "Aquaglow Sunscreen";
// productCategories[0] = "Sunscreen";
// productPrices[0] = 399.00;
// productInventory[0] = 50;

// productNames[1] = "SunGuard SPF 50";
// productCategories[1] = "Sunscreen";
// productPrices[1] = 420.00;
// productInventory[1] = 45;

// productNames[2] = "UVShield Matte Sunscreen";
// productCategories[2] = "Sunscreen";
// productPrices[2] = 380.00;
// productInventory[2] = 60;

// productNames[3] = "RadiantGlow Sunscreen";
// productCategories[3] = "Sunscreen";
// productPrices[3] = 450.00;
// productInventory[3] = 40;

// productNames[4] = "HydraMoist Cream";
// productCategories[4] = "Moisturiser";
// productPrices[4] = 349.00;
// productInventory[4] = 55;

// productNames[5] = "VitaminC Moisturiser";
// productCategories[5] = "Moisturiser";
// productPrices[5] = 399.00;
// productInventory[5] = 50;

// productNames[6] = "AloeHydra Moisturiser";
// productCategories[6] = "Moisturiser";
// productPrices[6] = 320.00;
// productInventory[6] = 65;

// productNames[7] = "NightRepair Moisturiser";
// productCategories[7] = "Moisturiser";
// productPrices[7] = 449.00;
// productInventory[7] = 40;

// productNames[8] = "GlowClean Facewash";
// productCategories[8] = "Cleanser";
// productPrices[8] = 299.00;
// productInventory[8] = 70;

// productNames[9] = "Charcoal Cleanser";
// productCategories[9] = "Cleanser";
// productPrices[9] = 250.00;
// productInventory[9] = 80;

// productNames[10] = "NeemPurify Cleanser";
// productCategories[10] = "Cleanser";
// productPrices[10] = 220.00;
// productInventory[10] = 75;

// productNames[11] = "GentleFoam Cleanser";
// productCategories[11] = "Cleanser";
// productPrices[11] = 280.00;
// productInventory[11] = 60;

// productNames[12] = "FreshToner";
// productCategories[12] = "Toner";
// productPrices[12] = 279.00;
// productInventory[12] = 65;

// productNames[13] = "RoseGlow Toner";
// productCategories[13] = "Toner";
// productPrices[13] = 299.00;
// productInventory[13] = 55;

// productNames[14] = "CucumberCool Toner";
// productCategories[14] = "Toner";
// productPrices[14] = 310.00;
// productInventory[14] = 50;

// productNames[15] = "PoreTight Toner";
// productCategories[15] = "Toner";
// productPrices[15] = 330.00;
// productInventory[15] = 45;

// productNames[16] = "Radiance Serum";
// productCategories[16] = "Serum";
// productPrices[16] = 499.00;
// productInventory[16] = 40;

// productNames[17] = "HydraBoost Serum";
// productCategories[17] = "Serum";
// productPrices[17] = 599.00;
// productInventory[17] = 35;

// productNames[18] = "VitaminC Serum";
// productCategories[18] = "Serum";
// productPrices[18] = 549.00;
// productInventory[18] = 30;

// productNames[19] = "AntiAgeing Serum";
// productCategories[19] = "Serum";
// productPrices[19] = 620.00;
// productInventory[19] = 25;
// Arrays.fill(productSalesCount, 0); 
// }


// public static void addProductToCart(Scanner sc ){

//     System.out.println("Available Products");
//     for(int i=0;i<TOTAL_PRODUCTS;i++){
//         if(productNames[i] !=null){
//         System.out.printf("ID : %d | %s | Price : $%.2f | Category:%s | Stock: %d\n",i,productNames[i],productPrices[i],productCategories[i],productInventory[i]);
//     }
// }
//     System.out.print("Enter Product Id to add: ");
//     int productId = sc.nextInt();
//     System.out.print("Enter Quantity: ");
//     int quantity = sc.nextInt();
//     sc.nextLine();

//     if(productId <0 || productId >= TOTAL_PRODUCTS || productNames[productId] == null){
//         System.out.println("Invalid Product ID");
//         return;
//     }
//     if(quantity <=0){
//         System.out.println("Quantity must be greater than 0");
//         return;
//     }
//     if(productInventory[productId] < quantity){
//         System.out.printf("Only %d units of %s available \n" , productInventory[productId],productNames[productId]);
//         return;
//     }

//     int idCart = cartProductId.indexOf(productId);

//     if(idCart >=0){
//         int currentQty = cartQuantities.get(idCart);
//         cartQuantities.set(idCart, currentQty+quantity);
//     }
//     else{
//         cartProductId.add(productId);
//         cartQuantities.add(quantity);
//     }

//     productInventory[productId] -=quantity;
//     System.out.printf("Added %d %s to cart\n",quantity,productNames[productId],productInventory[productId]);
//     calculateSubtotal();
// }

// public static void removeProductFromCart(Scanner sc){
//      System.out.println("Enter Product ID to remove:");
//      int id = sc.nextInt();
//      sc.nextLine();
//     if(cartProductId.isEmpty()){
//         System.out.println("Cart is empty ");
//         return;
//     }

//     int idCart = cartProductId.indexOf(id);
//     if(idCart < 0){
//         System.out.println("Error: Product not found");
//         return;
//     }

//     int productRemoved = cartQuantities.get(idCart);
//     productInventory[id] += productRemoved;
//     cartProductId.remove(idCart);
//     cartQuantities.remove(idCart);
//     System.out.printf("Removed %s from cart.Inventory restored:%d\n",productNames[id],productInventory[id]);
//     calculateSubtotal();


// }

// public static void updateQuantity(Scanner sc){
//     if(cartProductId.isEmpty()){
//         System.out.println("Cart is Empty.");
//         return;
//     }
//     System.out.println("Enter Product ID to update:");
//     int id = sc.nextInt();
//     System.out.print("Enter New Quantity:");
//     int newQuantity = sc.nextInt();
//     sc.nextLine();

//     int idCart = cartProductId.indexOf(id);
//     if(idCart <0){
//         System.out.println("Product not found in cart");
//         return;
//     }
//     int currentQty = cartQuantities.get(idCart);


//     if(newQuantity <=0){
//         System.out.println("Quantity updated to 0.Product removed \n");
//         removeProductFromCart(sc);
//         return;
//     }
//     int inventoryChange = newQuantity-currentQty;

//     if(inventoryChange > 0 && productInventory[id] < inventoryChange){
//         System.out.printf("Cannot Increase quantity. %d  %s left\n",productInventory[id],productNames[id]);
//         return;

//     }
//     productInventory[id] -= inventoryChange;
//     cartQuantities.set(idCart,newQuantity);
//     System.out.printf("Updated %s quantity from %d to %d \n",productNames[id],currentQty,newQuantity+currentQty,productInventory[id]);
//     productInventory[id] -=newQuantity;
//     cartProductId.remove(idCart);
//     cartQuantities.remove(idCart);
//     System.out.println("Stock Updated");
//     calculateSubtotal();


// }

// public static double calculateSubtotal(){
//     for(int i=0;i<cartProductId.size();i++){
//         int productId = cartProductId.get(i);
//         int quantity = cartQuantities.get(i);
//         double cost = productPrices[productId];
//         double total = cost*quantity;
//         cartSubtotal+=total;

//     }
//     System.out.printf("Your Cart total is %.2f \n",cartSubtotal );
//     return cartSubtotal;
    

// }

// public static void applyCoupon(String code,Scanner sc ){

//     System.out.println("Enter Coupon Code");
//     code = sc.nextLine();
//     if(code.equalsIgnoreCase(VALID_COUPON)){
//         discount = 0.10;
//         System.out.printf("Coupon %s applied ",VALID_COUPON);
//     }
//     else{
//         discount = 0.0;
//         System.out.println("Invalid Coupon");
//     }
// }

// public static void displayCartSummary(){
//     if(cartProductId.isEmpty()){
//         System.out.println("Your Shopping Cart is empty");
//         return;
//     }
//     calculateSubtotal();

//     // calculateShippingCharges(subtotalAfterDiscount);

//     System.out.println("CART SUMMARY");

//     for(int i=0;i<cartProductId.size();i++){
//         int productId = cartProductId.get(i);
//         int quantity = cartQuantities.get(i);
//         double price = productPrices[productId];
//         double total = price*quantity;
//         System.out.printf("%-25s $%-9.2f %-10d $%-9.2f\n",productNames[productId],price,quantity,total);

//     }

//     // double discount = cartSubtotal * discount;
//     // double finalAmount = subtotalAfterDiscount + shippingCost;
//     // System.out.printf()

    
// }

// private static void checkoutOrder(){
//     if(cartProductId.isEmpty()){
//         System.out.println("Cannot Checkout.Cart is Empty");
//         return;
//     }

//     for(int i=0;i<cartProductId.size();i++){
//         int productId = cartProductId.get(i);
//         int quantity = cartQuantities.get(i);
//         productSalesCount[productId] +=quantity;
//     }

//     System.out.println("\n Order Successfully placed");
//     // cartProductId.clear();
//     // cartQuantities.clear();
//     discount = 0.0;
// }


// public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     int choice = -1;
//     productsCatalog();
//     while(choice !=0){
//         System.out.println("\n Shopping Cart ");
//         System.out.println("1.Add Product");
//         System.out.println("2.Remove Product");
//         System.out.println("3.Update Quantity");
//         System.out.println("4.Apply Coupon");
//         System.out.println("5.Display Cart Summary");

//         System.out.println("6.Checkout");
//         // System.out.println("");
//         System.out.println("0. Exit/Quit");
//         System.out.print("Enter Choice:");
//         choice = sc.nextInt();

//         switch(choice){
//             case 0:
//             System.out.println("Thankyou for Shopping");
//             break;
//             case 1:
//             addProductToCart(sc);
//             break;
//             case 2:
//             removeProductFromCart(sc);
//             break;
//             case 3:
//             updateQuantity(sc);
//             break;
//             case 4:
//             applyCoupon(VALID_COUPON, sc);
//             case 6:
//             checkoutOrder();
//             default:
//             System.out.println("Invalid Choice");
//         }




//     }

    
//     addProductToCart(sc);
//     removeProductFromCart(sc);
//     updateQuantity(sc);
//     applyCoupon("Save10", sc);


// }


// }



//     // private int cartCount = 0;

// //     public Shopping(){
// //         productNames[0] = "MamaEarth Suncreen";
// //         productPrices[0] = 399.00;
// //         productCategories[0] = "Sunscreen";
// //         productInventory[0] = 100;

// //         productNames[1] = "MamaEarth Moisturizer";
// //         productPrices[1] = 399.00;
// //         productCategories[1] = "Moisturizer";
// //         productInventory[1] = 40;

// //         productNames[2] = "MamaEarth Cleanser";
// //         productPrices[2] = 299.00;
// //         productCategories[2] = "Skincare";
// //         productInventory[2] = 60;


// //     }

// //     public void addToCart(int productId,int quantity){

// //         String productName=productNames[productId];
// //         if(productId < 0 || productId >= totalProducts){
// //             System.out.println("Invalid Product");
// //             return;
// //         }
// //         if(quantity > productInventory[productId]){
// //             System.out.println("Not Enough Stock");
// //             return;
// //         }
// //         productInventory[productId] -= quantity;
// //         cartItems[cartCount] = productId;
// //         cartQuantities[cartCount] = quantity;
// //         cartCount++;
// //         System.out.printf(" %d Product %s added to cart \n",quantity,productName);
// //     }

// // public void removeFromCart(int cartId) {
// //     if (cartId < 0 || cartId >= cartCount) {
// //         System.out.println("Invalid Item ID");
// //         return; 
// //     }
// //     int productId = cartItems[cartId];
// //     int removedQuantity = cartQuantities[cartId];
// //     String productName = productNames[productId];
// //     productInventory[productId] += removedQuantity;
// //     for (int i = cartId; i < cartCount - 1; i++) {
// //         cartItems[i] = cartItems[i + 1];
// //         cartQuantities[i] = cartQuantities[i + 1];
  
// // }

// //   cartCount--;
// //   System.out.println(removedQuantity + "" + productName + "removed from cart");

    
// // }


// // public int updateQuantity(int cartId , int newQuantity){
// //     // if(cartId <0 ){
// //     //     System.out.print("Invalid cart ");
// //     //     return ;
// //     // }

// //     // if(cartItem )

// // }



