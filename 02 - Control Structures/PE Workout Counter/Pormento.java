import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String exerciseName = input.nextLine();
        int setsInput = input.nextInt();
        int repsInput = input.nextInt();
        int repsReset = 1;
        int totalReps = 0;
        
        System.out.println("Exercise: " + exerciseName);
        
        for (int sets = 1; sets <= setsInput; sets++) {
            System.out.printf("Set %d: ", sets);
            for (int reps = repsReset; reps <= repsInput; reps++) {
                System.out.printf(" %d ", reps);
                totalReps++;
            }
            System.out.println("");
            repsReset = 1;
        }
        
        System.out.println("Total Reps: " + totalReps);
        
    }
}