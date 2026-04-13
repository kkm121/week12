import java.util.Scanner;

public class Trigonometry {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter angle in degrees: ");
        double degrees = scanner.nextDouble();
        
        double radians = Math.toRadians(degrees);
        double sineValue = Math.sin(radians);
        double cosineValue = Math.cos(radians);
        double tangentValue = Math.tan(radians);
        
        System.out.println("For angle " + degrees + " degrees:");
        System.out.println("Sine: " + sineValue);
        System.out.println("Cosine: " + cosineValue);
        System.out.println("Tangent: " + tangentValue);
        
        scanner.close();
    }
}
