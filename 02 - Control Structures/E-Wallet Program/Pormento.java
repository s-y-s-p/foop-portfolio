import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("");
        double balance = input.nextDouble();
        
        int choice;
        
        do {
            System.out.print("");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("");
                    double add = input.nextDouble();
                    balance += add;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", add, balance);
                    break;
                case 2:
                    System.out.print("");
                    double subtract = input.nextDouble();
                    if (subtract > balance) {
                        System.out.println("Payment declined. Not enough balance.");
                    } else {
                        balance -= subtract;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", subtract, balance);
                    }
                    break;
                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case 4:
                    break;
                default:
                    System.out.print("Invalid choice.");
            }
        } while (choice != 4);
        
        System.out.println("Thank you!");
        System.out.printf("Final Balance: P%.2f%n", balance);
        
    }
}