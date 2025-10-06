// import java.util.*;

// public class ShoppingCartBasic{

//     // day3
//     private static final int totalProduct = 50;
//     private String[] productNames = new String[totalProduct];
//     private double[] productPrices = new double[totalProduct];
//     // private int[] productInventory = new int[totalProduct];
//     private int[] itemQuantities = new int [totalProduct];
//    // new variables for day4
//     // private int[] cartItems = new int[totalProduct];
//     // private int[] cartQuantities = new int[totalProduct];

//     private int itemCount =0;

//     private double shippingRate = 100.00;
//     private String appliedCoupon = " ";
//     private double discountPercentage = 0.0;

//     private int findItemId(String name){
//         for(int i=0;i<itemCount ; i++){
//             if(productNames[i] != null && productNames[i].equalsIgnoreCase(name)){
//                 return i;
//             }
//         }
//         return -1;
//     }

//     public void addProductcart(int choice , int quantity){
//         String productName = "";
//         double productPrice = 0.0;

//          switch(choice){
//             case 1:
//             productName = "MamaEarth Sunscreen";
//             productPrice = 400.00;
//             System.out.printf("\nProduct %s added to cart\n" , productName);
//             break;

//             case 2:
//             productName = "MamaEarth Moisturiser";
//             productPrice = 399.00;
//             System.out.printf("\nProduct %s added to cart\n" , productName);
//             break;

//             case 3:
//             productName = "MamaEarth Cleanser";
//             productPrice = 299.00;
//             System.out.printf("\nProduct %s added to cart\n" , productName);
//             break;

//             case 4:
//             productName = "MamaEarth Toner";
//             productPrice = 399.00;
//             System.out.printf("\nProduct %s added to cart\n" , productName);
//             break;

//             case 5:
//             productName = "MamaEarth Serum";
//             productPrice = 499.00;
//             System.out.printf("\nProduct %s added to cart\n" , productName);
//             break;

//             default :
//             System.out.println("Please Enter valid category number");
//             return;

//         }

//         int id = findItemId(productName);
//         if(id!=-1){
//             itemQuantities[id]+=quantity;
//             System.out.printf(" Product %s Quantity Updated \n", productName);
//         }
//         else{
//             if(itemCount>= totalProduct){
//                 System.out.println("Cart Full");
//                 return;
//             }

//             productNames[itemCount] = productName;
//             productPrices[itemCount] = productPrice;
//             itemQuantities[itemCount] = quantity;
//             itemCount++;
//             System.out.printf("Product %s Added \n " ,productName);

//         }

//     }

//     public boolean removeProductFromCart(String name){
//         int idRemove = findItemId(name);
//         if(idRemove !=-1){
//             productNames[idRemove] = productNames[itemCount -1];
//             productPrices[idRemove] = productPrices[itemCount -1];
//             itemQuantities[idRemove] = itemQuantities[itemCount-1];
//             productNames[itemCount -1] = null;
//             productPrices[itemCount -1] = 0.0;
//             itemQuantities[itemCount -1]= 0;
//             itemCount--;
//             System.out.printf("\n Item %s Removed from cart \n" ,name);
//             return true;
//         }
//         else{
//             System.out.println("Product not found");
//             return false;

//         }
//     }

//     public boolean updateQuantity(String name , int newQuantity){
//         int id = findItemId(name);
//         if((newQuantity <=0)){
//             return removeProductFromCart(name);
//         }
//         if(id !=-1){
//             itemQuantities[id] = newQuantity;
//             System.out.printf("Updated %s quantity to %d \n ",name , newQuantity);
//             return true;

//         }
//         else{
//             System.out.printf("Cannot update %s , Product not found",name);
//             return false;
//         }

//     }

//     public double calculateSubtotal(){
//         double subTotal =0.0;
//          for(int i=0;i<itemCount ;i++){
//             subTotal+=productPrices[i] * itemQuantities[i];
//          }
//          return subTotal;
//     }

//     public void applyCoupon(String couponCode){
//         this.appliedCoupon = "";
//         this.discountPercentage = 0.0;

//         if(couponCode.equals("SAVE10")){
//             this.discountPercentage = 0.10;
//             this.appliedCoupon = couponCode;
//             System.out.println("Coupon SAVE10 applied");
//         }
//         else if (couponCode.equals("FREESHIP")) {
//             this.appliedCoupon = couponCode;
//             System.out.println("Coupon FREESHIP is applied");
            
//         }
//         else{
//             System.out.println("Invalid COUPON");
//         }
//     }

//     public double shippingCharge(double subtotalAfterDiscount){
//         if(appliedCoupon.equals("FREESHIP") || subtotalAfterDiscount >= 500.00){
//             return 0.0;
//         }
//         else{
//             return shippingRate;
//         }
//     }

//         public void displayCartSummary(){
//         double subTotal = calculateSubtotal();
//         double totalDiscount = 0.0;
//         double savings;
//         System.out.println("Cart Summary");
//         if(itemCount == 0){
//             System.out.print( "Cart Empty" );
//             return;

//         }
//         System.out.println("ITEM | QTY | TOTAL");
//         for(int i=0;i<itemCount;i++){
//             double itemTotal = productPrices[i] * itemQuantities[i];
//             System.out.printf("%s | %d | $%.2f\n",productNames[i],itemQuantities[i],itemTotal);
//         }

//         System.out.printf("Subtotal : $%.2f \n",subTotal);

//         if(subTotal>1000.00){
//             double discountAmount = subTotal*0.10;
//             totalDiscount+=discountAmount;
//             System.out.printf("Discount : $%.2f\n",discountAmount);
//         }

//         if(this.discountPercentage >0.0){
//             double couponDiscount = subTotal * discountPercentage;
//             totalDiscount+=couponDiscount;
//             System.out.printf("Coupon %s : $%.2f\n",this.appliedCoupon,couponDiscount);
//         }

//         double subtotalAfterDiscount = subTotal-totalDiscount;
//         double shipping = shippingCharge(subtotalAfterDiscount);
//         System.out.printf("Shipping : $%.2f \n",shipping);
//         double cartTotal = subtotalAfterDiscount + shipping;
//         System.out.printf("Final Total : $%.2f\n" , cartTotal);
//         savings = subTotal-totalDiscount-shipping;
//         System.out.printf("Savings : %.2f \n",savings);
//     }
    
//     public static void main(String[] args){
//         ShoppingCartBasic cart = new ShoppingCartBasic();
//         Scanner sc = new Scanner(System.in);
//         boolean isShopping = true;

//         while(isShopping){
//         System.out.println("Select Product Category and 0 to checkout");
//         System.out.printf(" \n 1.Sunscreen \n 2.Moisturiser \n 3.Cleanser \n 4.Toner \n 5.Serum  \n");

//         int choice = sc.nextInt();
//         sc.nextLine();

//         if(choice == 0 ){
//             isShopping = false;
//             break;
//         }
//         System.out.print("Enter Quantity: ");
//         int quantity = sc.nextInt();
//         sc.nextLine();

//         cart.addProductcart(choice,quantity);

//         }

//         cart.updateQuantity("Mama Earth Moisturiser", 3); 
//         cart.removeProductFromCart("Mama Earth Cleanser");
//         cart.applyCoupon("SAVE10");
//         cart.displayCartSummary();
//         sc.close();



//     }
//         //day1
//         // Scanner sc = new Scanner(System.in);
//         // String productName = "MamaEarth Sunscreen";
//         // double productPrice = 400.00;
//         // int productQuantity = 2;
//         // double itemTotal = productPrice * productQuantity;
//         // double subTotal = itemTotal;
//         // double discountPercentage = 0.10;
//         // double discountAmount = subTotal * discountPercentage;
//         // double subtotalAfterDiscount = subTotal - discountAmount;
//         // double shippingRate = 100.00;
//         // double cartTotal = subtotalAfterDiscount + shippingRate; 

//         // System.out.println("Product Name: " + productName);
//         // System.out.println("Product Price: $" + productPrice);
//         // System.out.println("Quantity :" + productQuantity);
//         // System.out.println("Item Total $:" + itemTotal);
//         // System.out.println("Discount Amount $: " +  discountAmount);
//         // System.out.println("Shipping Rate: $ "+ shippingRate);
//         // System.out.println("Cart Total: $ "+ cartTotal);

//         //day2
//         // Scanner sc = new Scanner(System.in);

//         // double cartSubtotal = 0.0;
//         // int itemCount = 0;

//         // boolean isShopping = true;
//         // System.out.print("Select Product Category and 0 to checkout");
//         // System.out.printf(" \n 1.Sunscreen \n 2.Moisturiser \n 3.Cleanser \n 4.Toner \n 5.Serum  \n");


//         // while(isShopping){
//         //     // itemCount++;
//         //     int choice = sc.nextInt();
//         // sc.nextLine();
//         //     if(choice == 0){
//         //         isShopping = false;
//         //         break;
//         //     }

//         //     productName = "";
//         //     productPrice = 0.0;

//         //      switch(choice){
//         //     case 1:
//         //     productName = "Mama Earth Sunscreen";
//         //     productPrice = 400.00;
//         //     break;

//         //     case 2:
//         //     productName = "Mama Earth Moisturiser ";
//         //     productPrice = 399.00;
//         //     break;

//         //     case 3:
//         //     productName = " Mama Earth Cleanser";
//         //     productPrice = 299.00;
//         //     break;

//         //     case 4:
//         //     productName = "Mama Earth Toner";
//         //     productPrice = 399.00;
//         //     break;

//         //     case 5:
//         //     productName = "Mama Earth Serum";
//         //     productPrice = 499.00;
//         //     break;

//         //     default :
//         //     System.out.println("Please Enter valid category number");
//         //     continue;

//         // }

//         // System.out.println("Enter Quantity for " + productName);
//         // productQuantity = sc.nextInt();
//         // sc.nextLine();

//         // itemTotal = 0.0;

//         //     itemTotal = productPrice * productQuantity;

//         //     cartSubtotal += itemTotal;
//         //     itemCount += productQuantity;

//         //     System.out.printf("Added %d x %s. Item Total: $%.2f\n", productQuantity, productName, itemTotal);

//         // }
//         //  System.out.printf("Subtotal: $%.2f\n", cartSubtotal);


//         // double discount = 0.0;
//         // if(cartSubtotal >=1000){
//         //     discount = cartSubtotal * 0.10;
//         //     System.out.print("Discount Amount " + discount);
//         // }
//         //  subtotalAfterDiscount = cartSubtotal - discount;
//         //  double shipping ;

//         //  if(subtotalAfterDiscount>=500){
//         //     shipping = 0.0;
//         //     System.out.println(" Hurray! You have claimed Free Shipping");
//         //  }
//         //  else{
//         //     shipping = 100.00;
//         //     System.out.print("Shipping $ " + shipping);
//         //  }

//         //  cartTotal = subtotalAfterDiscount+shipping;
//         //  System.out.print("Total Amount "+ cartTotal);
        




    

// }