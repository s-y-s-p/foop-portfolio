import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("");
        String name = input.nextLine();
        System.out.print("");
        int firstQ = input.nextInt();
        System.out.print("");
        int secondQ = input.nextInt();
        System.out.print("");
        int thirdQ = input.nextInt();
        System.out.print("");
        int fourthQ = input.nextInt();

        double average = (double) (firstQ + secondQ + thirdQ + fourthQ) / 4;
        
        System.out.println("Name: " + name);
        System.out.printf("Average: %.2f%n", average);
        
        if (average >= 90) {
            System.out.println("Descriptor: Outstanding");
            System.out.println("Remarks: Passed");
        } else if (average >= 85) {
            System.out.println("Descriptor: Very Satisfactory");
            System.out.println("Remarks: Passed");
        } else if (average >= 80) {
            System.out.println("Descriptor: Satisfactory");
            System.out.println("Remarks: Passed");
        } else if (average >= 75) {
            System.out.println("Descriptor: Fairly Satisfactory");
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Descriptor: Did Not Meet Expectations");
            System.out.println("Remarks: Failed");
        }
        
        if (average >= 98) {
            System.out.println("Honor: With Highest Honors");
        } else if (average >= 95) {
            System.out.println("Honor: With High Honors");
        } else if (average >= 90) {
            System.out.println("Honor: With Honors");
        } else {
            System.out.println("Honor: None");
        }
        
    }
}