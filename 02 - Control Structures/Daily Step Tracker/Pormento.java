import java.util. Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("");
        int days = input.nextInt();
        input.nextLine();
        
        int totalSteps = 0;
        int goal = 0;
        
        for (int repetition = 1; repetition <= days; repetition++) {
            System.out.print("");
            int steps = input.nextInt();
            totalSteps = totalSteps + steps;
            if (steps >= 10000) {
                goal++;
            }
            System.out.printf("Day %d: %d steps %n", repetition, steps);
        }
        
        double averageSteps = (double) totalSteps / days;
        
        System.out.println("Total Steps: " + totalSteps);
        System.out.printf("Average Steps: %.2f%n", averageSteps);
        System.out.println("Days Goal Reached: " + goal);
    
    }
}