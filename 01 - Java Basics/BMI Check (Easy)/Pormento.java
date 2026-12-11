import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("");
        String name = input.nextLine();
        System.out.print("");
        double weight = input.nextDouble();
        System.out.print("");
        double height = input.nextDouble();
        
        double heightMeters = (double) height * 0.01;
        
        double bmi = weight / (heightMeters * heightMeters);
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", heightMeters);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: %b%n", normal);
    }
}