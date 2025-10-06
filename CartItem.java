public class CartItem{
    private Product product;
    private int quantity;
    private double itemTotal;

    public CartItem(Product product , int quantity){
        this.product = product;
        setQuantity(quantity);
    }
    
    public CartItem(){
        this.product = null;
        this.quantity = 1;
        this.itemTotal = 0.00;
    }
    public double calculateItemTotal(){
        this.itemTotal = this.product.getPrice() * this.quantity;
        return this.itemTotal;
    }

    public void displayy(){
        System.out.printf("%s:$%.2f \n",this.product.getName() ,this.getProduct().getPrice());
    }

    public Product getProduct(){
        return product;
    }
    public int getQuantity(){
        return quantity;
    }
    
    public double getItemTotal(){
        return itemTotal;

    }
     public void setQuantity(int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity my be greater than 0");
            
        }
        if (quantity > product.getStockQuantity()) {
            System.out.println("Few stocks left");
        }
        this.quantity = quantity;
        calculateItemTotal();
    }
}