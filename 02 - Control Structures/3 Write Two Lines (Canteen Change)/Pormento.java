import java.util.Scanner;

public class Pormento {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the price of your meal: ");
        double price = input.nextDouble();
        System.out.print("Enter the quantity: ");
        int quantity = input.nextInt();
        System.out.print("Enter the amount of cash given: ");
        double cash = input.nextDouble();
        
        double total = price * quantity;
        double change = cash - total;
        
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f%n", change);
    }
}