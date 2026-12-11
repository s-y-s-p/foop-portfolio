import java.util.Scanner;

public class Pormento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int rowInput = input.nextInt();
        int colInput = input.nextInt();
        int seat = 1;
        
        for (int row = 1; row <= rowInput; row++) {
            System.out.printf("Row %d: ", row);
            for (int col = 1; col <= colInput; col++) {
                System.out.printf(" %d ", seat);
                seat++;
            }
            System.out.println("");
        }
        
        seat = seat - 1;
        
        System.out.println("Total Seats: " + seat);
        
    }
}