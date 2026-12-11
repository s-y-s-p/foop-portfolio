import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String borrowerName = input.nextLine();
        System.out.print("Enter the book type (letter): ");
        char bookType = input.next().charAt(0);
        System.out.print("Enter the number of days overdue: ");
        int daysOverdue = input.nextInt();
        
        double finePerDay = 0.00;
        
        if (bookType == 'R') {
            finePerDay = 20.00;
        } else if (bookType == 'F') {
            finePerDay = 10.00;
        } else if (bookType == 'C') {
            finePerDay = 5.00;
        } else {
            finePerDay = 1000000.00;
            System.out.println("\nLEAVE.\n\n\n\n\n\n\n\n\n\n");
        }
        
        double totalFine = daysOverdue * finePerDay;
        
        System.out.printf("Borrower: %s%n", borrowerName);
        System.out.printf("Days Overdue: %d%n", daysOverdue);
        System.out.printf("Fine: P%.2f%n", totalFine);
        
        if (totalFine >= 100.00) {
            System.out.println("Borrowing: Suspended");
        } else {
            System.out.println("Borrowing: Allowed");
        }
        
    }
}