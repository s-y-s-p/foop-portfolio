import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int ATTENDANCE = 5;
        
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter your weekly allowance: ");
        double allowance = input.nextDouble();
        double dailyAllowance = allowance / ATTENDANCE;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weekly Allowance: P%.2f%n", allowance);
        System.out.printf("Daily Allowance: P%.2f%n", dailyAllowance);
    }
}