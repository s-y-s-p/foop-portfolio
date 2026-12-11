import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        final double TURONPRICE = 15.00;
        final int STOCK = 120;
        
        System.out.print("");
        int days = input.nextInt();
        int totalSold = 0;
        double totalSales = 0;
        int soldOut = 0;
        
        for (int repetitions = 1; repetitions <= days; repetitions++) {
            System.out.print("");
            int turonSold = input.nextInt();
            System.out.printf("Day %d: %d pieces %n", repetitions, turonSold);
            totalSold = totalSold + turonSold;
            totalSales = (double) (turonSold * TURONPRICE) + totalSales;
            if (turonSold >= STOCK) {
                soldOut = soldOut + 1;
            }
        }
        
        double average = (double) totalSold / days;
        
        System.out.println("Total Pieces: " + totalSold);
        System.out.printf("Total Sales: P%.2f%n", totalSales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.println("Sold-Out Days: " + soldOut);
        
    }
}