import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("");
        String itemName = input.nextLine();
        System.out.print("");
        double price = input.nextDouble();
        System.out.print("");
        double savings = input.nextDouble();
        
        int weeks = 0;
        ///double totalSaved = 0;
        double add = savings;
        
        while (savings < price) {
            weeks++;
            //totalSaved = totalSaved + savings;
            System.out.printf("Week %d: P%.2f%n", weeks, savings);
            savings += add;
        }
        
        int repetitions = 1;
        
        if (savings > price || repetitions == 1) {
            weeks++;
            System.out.printf("Week %d: P%.2f%n", weeks, savings);
            repetitions++;
        }
        
        double extraMoney = savings - price;
        
        System.out.println("Item: " + itemName);
        System.out.println("Weeks Needed: " + weeks);
        System.out.printf("Extra Money: P%.2f%n", extraMoney);
        
    }
}