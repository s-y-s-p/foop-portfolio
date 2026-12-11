import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int floorInputFrom = input.nextInt();
        int floorInputTo = input.nextInt();
        int unitsPerFloor = input.nextInt();
        int unitNumber = 1;
        int totalUnits = 0;
        
        for (int floor = floorInputFrom; floor <= floorInputTo; floor++) {
            if (floor == 13) {
                continue;
            }
            System.out.printf("Floor %d: ", floor);
            for (int units = 1; units <= unitsPerFloor; units++) {
                unitNumber = floor * 100 + units;
                System.out.printf(" %d ", unitNumber);
                totalUnits += 1;
            }
            System.out.println("");
        }
        
        System.out.println("Total Units: " + totalUnits);
        
    }
}