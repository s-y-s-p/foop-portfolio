public class CoopItem {
    
    //attributes
    private String name;
    private double price;
    private int stock;
    
    //contructor
    public CoopItem(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    
    //getters
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public int getStock() {
        return stock;
    }
    
    //setter
    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }
    
    //method
    public void showInfo() {
        System.out.printf("Item: %s%nPrice: P%.2f%nStock: %d%n", name, price, stock);
    }
    
}