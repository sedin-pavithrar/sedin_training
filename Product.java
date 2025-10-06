public class Product extends Item {
    private int productId;
    private String name;
    protected double price;
    private String category;
    private int stock;

    public Product(int productId,String name, double price, String category, int stock) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.category = category;
        this.stock = stock;
    }

    public Product(){
        this(1,"Aquaglow Sunscreen",399.00,"Sunscreen",50);
    }


@Override
    public double calculateShipping(){
        return 5;
    }
@Override
    public double calculatePrice(){
        return this.price;
    }

@Override
    public boolean updateStock(int quantityChange) {
        int newStock = this.stock + quantityChange;
        if (newStock >= 0) {
            this.stock = newStock;
            System.out.printf("%s quantity updated:%d\n", this.name, this.stock);
            return true;
        } else {
            System.out.printf("Can't reduce stock fpr %s.Only %d in stock.\n", this.name, this.stock);
            return false;
        }
    }
@Override
    public void display() {
        System.out.printf("Name: %s",this.productId);
        System.out.printf("Price:$%.2f \n ",this.calculatePrice());
        System.out.printf("Category:%s\n",this.category);
        System.out.printf("Stock:%d\n",this.stock);
        System.out.printf("Estimated Shipping: $%.2f \n",this.calculateShipping());
    }

    public int getProductId() 
    {
         return productId; 
    }
    public String getName()
     { 
        return name;
     }
    public double getPrice()
     {
         return price; 
    }
    public int getStockQuantity() 
    {
         return stock;
   }
         public void setName(String name) {
        if (name == null || name.isEmpty()) 
        {
            System.out.println("Name should not be empty");
        }
        else
        {
        this.name = name;
        }
    }
    public void setPrice(double price) {
        if (price <= 0){
            System.out.println("Price must be positive");
        }
        else
        {
        this.price = price;
        }
    }
}
