import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int repetitions = input.nextInt();
        int grades;
        int pass = 0;
        int fail = 0;
        
        for (int order = 0; order < repetitions; order++) {
            grades = input.nextInt();
            if (grades >= 75) {
                pass++;
            } else {
                fail++;
            }
        }
        
        System.out.println("Results:");
        System.out.println("Pass: " + pass);
        System.out.println("Fail: " + fail);
        
    }
}

//how to put arrays here? idk