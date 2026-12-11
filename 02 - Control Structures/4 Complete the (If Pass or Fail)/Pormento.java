import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter your grade: ");
        int grade = input.nextInt();
        
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
        
        if (grade >= 75) {
            System.out.println("Remarks: Passed");
            
        }
        else {
            System.out.println("Remarks: Failed");
            
        }
    }
}