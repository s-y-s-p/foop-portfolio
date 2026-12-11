import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double price = input.nextDouble();
        int stock = input.nextInt();
        
        //CoopItem item = new CoopItem("Yellow Pad", 35, 120);
        CoopItem item = new CoopItem(name, price, stock);
        double newPrice = input.nextDouble();
        
        item.getName();
        item.getPrice();
        item.getStock();
        
        item.showInfo();
        item.setPrice(newPrice);
        System.out.println("After price update:");
        item.showInfo();
    }
}