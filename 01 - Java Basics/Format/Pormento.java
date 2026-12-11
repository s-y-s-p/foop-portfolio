public class Pormento {
    public static void main(String[] args) {
        String name = "Mount Apo";
        int height = 2954;
        float heightFeet = height * 3.28084f;
        
        System.out.printf("Mountain: %s%n", name);
        System.out.printf("Height: %d meters %n", height);
        System.out.printf("Height in feet: %.2f%n", heightFeet);
    }
}