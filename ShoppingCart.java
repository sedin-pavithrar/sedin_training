import java.util.*;
public class ShoppingCart {

    private List<CartItem> items;
    private double subtotal;
    private double shipping;
    private double discount;
    private final double shippingCharges;
    private double finalTotal;
    
    public ShoppingCart(){
        this.items = new ArrayList<>();
        this.shippingCharges = 5.00;
    }
     
    private boolean isValidCoupon(String coupon){
        return coupon.equalsIgnoreCase("Save10");
    }
   
    public double calculateTotal() {
    subtotal = 0.0;
    for (CartItem item : items) 
    {
        subtotal += item.calculateItemTotal();
    }
    if(subtotal>500)
    {
        shipping = 0.0;
    }
    else
    {
        shipping = shippingCharges;
    }

    double effectiveDiscount = discount;
    if(effectiveDiscount> subtotal){
        effectiveDiscount=subtotal;
    }
    finalTotal = subtotal - effectiveDiscount + shipping;
    System.out.println("Subtotal:$"+String.format("%.2f",subtotal));
    System.out.println("Discount:-$"+String.format("%.2f",effectiveDiscount));
    System.out.println("Shipping:+$"+String.format("%.2f",shippingCharges));
    System.out.println("Final Total:$"+String.format("%.2f",finalTotal));
    return finalTotal;
}

public void addItem(Product product, int quantity) {
    if (quantity <= 0) {
        System.out.println("Quantity must be greater than 0");
        return;
    }

    if (product.getStockQuantity() < quantity) {
        System.out.printf("Insufficient stock for %s. Only %d available%n", product.getName(), product.getStockQuantity());
        return;
    }

    for (CartItem item : items) {
        if (item.getProduct().getProductId() == product.getProductId()) { 
            item.setQuantity(item.getQuantity() + quantity);
            System.out.printf("Increased quantity of %s to %d%n", product.getName(), item.getQuantity());
            calculateTotal();
            return;
        }
    }

    CartItem newItem = new CartItem(product, quantity);
    this.items.add(newItem);
    System.out.printf("Added %d %s to the cart.%n", quantity, product.getName());
    calculateTotal();
}


public void removeItem(int id){
    if(id >0 && id<=items.size()){
        CartItem removedCartItem = items.remove(id-1);
        System.out.printf("Removed %s from Cart \n",removedCartItem.getProduct().getName());
        calculateTotal();
    }
    else{
        System.out.printf("Product not found");
    }
}

public void applyCoupon(String coupon) {
        if (isValidCoupon(coupon)) {
            this.discount = subtotal * 0.10;
            System.out.println("Coupon applied:10% off");
        } else {
            System.out.println("Invalid coupon code.");
        }
        calculateTotal();
    }


public void applyDiscount(double amount){
    if(amount >=0){
        this.discount = amount;
        System.out.printf("Discount of $%.2f applied %n",this.discount);
        calculateTotal();
    }
    else{
        System.out.println("Discount amount should be positive");
    }
}

public List<CartItem> getItems() {
    return this.items;
}
public double getSubtotal()
 {
     return subtotal;
 }
    public double getDiscount() 
    { 
        return discount;
    }
    public double getShippingCharges()
     {
         return shippingCharges;
     }
    public double getFinalTotal()
     {
         return finalTotal;
     }

public OrderSummary checkout() {
    if (items.isEmpty()) {
        System.err.println("Checkout failed: Cart is empty.");
        return null;
    }

    System.out.println("\nStarting Checkout");
    for (CartItem item : items) {
        Product product = item.getProduct();
        int quantity = item.getQuantity();

        boolean stockUpdated = product.updateStock(-quantity);
        if (!stockUpdated) {
            System.out.printf("Checkout failed: %s has insufficient stock.", product.getName());
            return null;
        }
    }

    OrderSummary summary = new OrderSummary(subtotal, discount, shippingCharges, finalTotal, items);
    items.clear();
    subtotal = 0.0;
    discount = 0.0;
    finalTotal = 0.0;

    System.out.println("\nCheckout done successfully.Thankyou!");
    return summary;
}


}
