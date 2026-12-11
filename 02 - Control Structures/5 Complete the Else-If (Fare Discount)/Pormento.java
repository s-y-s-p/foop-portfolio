import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       
        System.out.println("Enter your passenger type: ");
        char passengerType = input.next().charAt(0);
        
        double discount = 0.20;
        double minFare = 13.00;
        double discountedFare = minFare - (discount * minFare);
        
        if (passengerType == 'S' || passengerType == 's') {
            System.out.println("Passenger: Student");
            System.out.printf("Fare: P%.2f%n", discountedFare);
        } else if (passengerType == 'C' || passengerType == 'c') {
            System.out.println("Passenger: Senior Citizen");
            System.out.printf("Fare: P%.2f%n", discountedFare);
        } else if (passengerType == 'P' || passengerType == 'p') {
            System.out.println("Passenger: PWD");
            System.out.printf("Fare: P%.2f%n", discountedFare);
        } else if (passengerType == 'R' || passengerType == 'r') {
            System.out.println("Passenger: Regular");
            System.out.printf("Fare: P%.2f%n", minFare);
        } else {
            System.out.println("Invalid passsenger type");
        }
        
    }
}