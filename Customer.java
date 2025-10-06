import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private String email;
    private String address;
    private ShoppingCart currentCart;
    private List<OrderSummary> cartHistory;

    public Customer(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.currentCart = new ShoppingCart();
        this.cartHistory = new ArrayList<>();
    }

    public boolean placeOrder() {
        OrderSummary orderDetails = this.currentCart.checkout();
        if (orderDetails!= null) {
            this.cartHistory.add(orderDetails);
            System.out.printf("\nOrder placed for %s total of $%.2f \n", this.name, orderDetails.getFinalTotal());
            this.currentCart = new ShoppingCart();
            return true;
        }
        return false;
    }

    public void viewOrderHistory() {
        System.out.printf("\n%s's Order History %d Orders \n", this.name, this.cartHistory.size());
        if (this.cartHistory.isEmpty()) {
            System.out.println("No past orders");
            return;
        }

        for (OrderSummary order:this.cartHistory) {
            order.display();
        }
        
    }
    
    public ShoppingCart getCurrentCart()
     {
         return currentCart;
     }
}
