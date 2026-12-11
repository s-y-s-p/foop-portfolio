import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double boatFare = 30.00;
        double beachFee = 150.00;
        double cottageFee = 1500.00;
        
        System.out.print("What is the group leader's name? ");
        String leader = input.nextLine();
        System.out.print("What is the total number of people? ");
        int people = input.nextInt();
        System.out.print("What is your total travel time in minutes? ");
        int travelTime = input.nextInt();
        System.out.print("What is the budget per person? ");
        double budget = input.nextDouble();
        
        double costBoat = (boatFare * 2 * people);
        double costBeach = (beachFee * people);
        double total = costBoat + costBeach + (cottageFee);
        double perPerson = total / people;
        
        int hours = travelTime/60;
        int minutes = travelTime % 60;
        boolean withinBudget = perPerson <= budget; 
        
        String amount = "Amount (P)";
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%n", leader);
        System.out.printf("Group Size: %d%n", people);
        
        System.out.print("Item");
        System.out.printf("%14s%n", amount);
        System.out.printf("Boat Fare %12.2f%n", costBoat);
        System.out.printf("Entrance Fee %12.2f%n", costBeach);
        System.out.printf("Cottage %12.2f%n", cottageFee);
        System.out.printf("Total %12.2f%n", total);
        System.out.printf("Per Person %12.2f%n", perPerson);
        
        System.out.println("Travel Time: " + hours + " hr " + minutes + " min");
        System.out.printf("Within Budget: %b%n", withinBudget);
    }
}