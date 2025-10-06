public class DigitalProduct extends Product {
    private double downloadSize;
    public DigitalProduct(int productId,String name , double price,String category , int stockQuantity , double downloadSize){
        super(productId, name, price, category, stockQuantity);
        this.downloadSize = downloadSize;
    }

    @Override
    public double calculateShipping(){
        return 0.0;
    }

    @Override
    public void display(){
        System.out.println("Digital Product");
        double finalPrice = super.calculatePrice();
        System.out.printf("ID: %s\n",getProductId(),finalPrice);
        System.out.printf("Name:%s\n",getName());
        System.out.printf("Price:$%.2f\n",finalPrice);
        System.out.printf("Download SIze: %.2fMB\n",this.downloadSize);
        System.out.printf("Shipping Cost:$%.2f",this.calculateShipping());
    }

    public double getDownloadSize(){
        return downloadSize;
    }
    
}
