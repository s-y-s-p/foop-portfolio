public class Pormento {
    public static void main(String [] args) {
        int total = 4000;
        int hour = total / 3600;
        int min = (total % 3600) / 60;
        int sec = total % 60;
        
        double average = (double) (85 + 90 + 78) / 3;
        
        boolean isTrue = 4000 % 2 == 0;
        
        System.out.println("4000 seconds = " + hour + " hr " + min + " min " + sec + " sec");
        System.out.println("Average of 85, 90, 78 = " + average);
        System.out.println("Is 4000 even? " + isTrue);
    }
}