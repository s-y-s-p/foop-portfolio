import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter your Written Work average: ");
        double ww = input.nextDouble();
        System.out.print("Enter your Performance Task average: ");
        double pt = input.nextDouble();
        
        final double BEFOREEXAM = (ww * 0.20) + (pt * 0.50);
        final double SCORENEEDED = (75 - BEFOREEXAM) / 0.30;
        final double HIGHESTGRADE = (100 * 0.30) + BEFOREEXAM;

        System.out.printf("%nName: %s%n", name);
        System.out.printf("Written Work: %.2f%n", ww);
        System.out.printf("Performance Task: %.2f%n", pt);
        System.out.printf("Grade Before Exam: %.2f%n", BEFOREEXAM);
        System.out.printf("Exam Score Needed: %.2f%n", SCORENEEDED);
        System.out.printf("Highest Possible Grade: %.2f%n", HIGHESTGRADE);
    }
}