public class Uniform extends CoopItem {
    private String size;
    
    public Uniform(String name, double price, String size) {
        super(name, price);
        this.size = size;
    }
    
    public String getSize() {
        return size;
    }
    
    public void setSize(String size) {
        switch (size) {
            case "S", "M", "L", "XL":
                this.size = size;
                break;
            default:
                System.out.printf("Invalid size: %s. Only S, M, L, or XL is allowed.%n", size);
                break;
        }
    }
    
    @Override
    public void showInfo() {
        super.showInfo();
        System.out.printf("Size: %s%n", size);
    }
    
}