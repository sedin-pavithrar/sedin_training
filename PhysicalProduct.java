public class PhysicalProduct extends Product{
    private double weight;
    private String dimension;

    public PhysicalProduct(int productId,String name , double price , String category , int stockQuantity , double weight,String dimension){
        super(productId, name, price, category, stockQuantity);
        this.weight = weight;
        this.dimension = dimension;
    }
    @Override

    // Basic shipping: $5 + $5 per gram of weight
    public double calculateShipping(){
        double baseShipping = super.calculateShipping(); 
        double weightcharge = this.weight * 5.0;
        return baseShipping + weightcharge;
    }
     @Override
    public void display(){
        System.out.println("Physical Product");
        double finalPrice = super.calculatePrice();
        System.out.printf("Name: %s\n",getName());
        System.out.printf("Price:$%.2f",finalPrice);
        System.out.printf("Weight:%.2fg\n",this.weight);
        System.out.printf("Dimension:%s\n",this.dimension);
        System.out.printf("Shipping Cost:$%.2f ",this.calculateShipping());
    }
    public double getWeight(){
        return weight;
    }
    public String getDimension(){
        return dimension;
    }

}
