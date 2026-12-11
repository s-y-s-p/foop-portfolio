import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("");
        int mealNumber = input.nextInt();
        input.nextLine();
        System.out.print("");
        int quantity = input.nextInt();
        
        String mealName;
        double price;
        
        switch (mealNumber) {
            case 1: 
                mealName = "Chicken Adobo with Rice";
                price = 65.00;
                break;
            case 2:
                mealName = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3:
                mealName = "Pancit Canton";
                price = 45.00;
                break;
            case 4:
                mealName = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default:
                mealName = "";
                price = 0.00;
        }
        
        double totalCost = price * quantity;
        
        if (mealNumber >=5 || mealNumber < 1) {
            System.out.print("Invalid meal number");
        } else {
        System.out.printf("Meal: %s%n", mealName);
        System.out.printf("Price: P%.2f%n", price);
        System.out.printf("Quantity: %d%n", quantity);
        System.out.printf("Total: P%.2f%n", totalCost);
        }
        
    }
}