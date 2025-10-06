import java.util.*;

public class OrderSummary {
private final double subtotal;
private final double discount;
private final double shipping;
private final double finalTotal;
private final List<CartItem> purchasedItems;


public OrderSummary(double subtotal,double discount,double shipping,double finalTotal,List<CartItem> items){
    this.subtotal = subtotal;
    this.discount = discount;
    this.shipping = shipping;
    this.finalTotal = finalTotal;
    this.purchasedItems = new ArrayList<>();
    for (CartItem item : items) {
    Product product = item.getProduct();
    int quantity = item.getQuantity();
    CartItem sum = new CartItem(product, quantity);
    this.purchasedItems.add(sum);
}

}

 public void display() {
        System.out.println("Items Purchased:");
        for (CartItem item : purchasedItems) {
            System.out.printf("%s",item.getProduct().getName());
            System.out.printf("%d",item.getQuantity());
            System.out.printf("Total:$%.2f",item.getItemTotal());
        }
    }

    public double getFinalTotal()
     {
         return finalTotal; 
    }
}
