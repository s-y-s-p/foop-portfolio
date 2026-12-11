import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double PRICE = 285.00;
        final int SHIRTPACK = 5;
        System.out.print("How many shirts do you want to order? ");
        int numberShirts = input.nextInt();
        input.nextLine();
        System.out.print("What is your full name? ");
        String name = input.nextLine();
        System.out.print("What is your size? ");
        String size = input.nextLine();
        char sizeChar = size.charAt(0);
        System.out.print("What amount have you paid so far? ");
        double paid = input.nextDouble();
        
        int fullPacks = numberShirts / SHIRTPACK;
        int looseShirts = numberShirts % SHIRTPACK;
        double totalCost = numberShirts * PRICE;
        double balance = totalCost - paid;
        int percent = (int) (paid / totalCost * 100);
        boolean fullyPaid = paid >= totalCost;
        
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n", sizeChar);
        System.out.printf("Shirts: %d%n", numberShirts);
        System.out.printf("Packs of 5: %d%n", fullPacks);
        System.out.printf("Loose Shirts: %d%n", looseShirts);
        System.out.printf("Total Cost: P%.2f%n", totalCost);
        System.out.printf("Amount Paid: P%.2f%n", paid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percent);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
    }
}