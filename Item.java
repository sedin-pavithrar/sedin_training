abstract class Item  {
    abstract double calculatePrice();
    abstract void display();
    abstract double calculateShipping();
    abstract boolean updateStock(int quantityChange);
}
