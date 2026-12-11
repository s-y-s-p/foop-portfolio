import java.util.Scanner;

public class Pormento {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int one = input.nextInt();
        int two = input.nextInt();
        int three = input.nextInt();
        int four = input.nextInt();
        int five = input.nextInt();
        //int[] order = {1, 2, 3, 4, 5};
        int[] favNum = {one, two, three, four, five};
        
        System.out.println("Your favorite numbers are:");
        for (int order = 0; order < favNum.length; order++) {
            System.out.println("Number " + (order + 1) + ": " + favNum[order]);
        }
        
        //System.out.println("Your favorite numbers are:");
        //System.out.println("Number " + order[0] + ": " + favNum[0]);
        //System.out.println("Number " + order[1] + ": " + favNum[1]);
        //System.out.println("Number " + order[2] + ": " + favNum[2]);
        //System.out.println("Number " + order[3] + ": " + favNum[3]);
        //System.out.println("Number " + order[4] + ": " + favNum[4]);
    }
    
}