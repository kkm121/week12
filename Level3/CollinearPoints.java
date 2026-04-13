import java.util.Scanner;

public class CollinearPoints {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter x1: ");
        double x1 = scanner.nextDouble();
        System.out.print("Enter y1: ");
        double y1 = scanner.nextDouble();
        
        System.out.print("Enter x2: ");
        double x2 = scanner.nextDouble();
        System.out.print("Enter y2: ");
        double y2 = scanner.nextDouble();
        
        System.out.print("Enter x3: ");
        double x3 = scanner.nextDouble();
        System.out.print("Enter y3: ");
        double y3 = scanner.nextDouble();
        
        double slopeAB = (y2 - y1) / (x2 - x1);
        double slopeBC = (y3 - y2) / (x3 - x2);
        double slopeAC = (y3 - y1) / (x3 - x1);
        
        double area = 0.5 * (x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2));
        
        System.out.println("Using Slope Formula:");
        if (slopeAB == slopeBC) {
            if (slopeBC == slopeAC) {
                System.out.println("Points are collinear.");
            } else {
                System.out.println("Points are not collinear.");
            }
        } else {
            System.out.println("Points are not collinear.");
        }
        
        System.out.println("Using Area Formula:");
        if (area == 0.0) {
            System.out.println("Points are collinear (area is 0).");
        } else {
            System.out.println("Points are not collinear (area is not 0).");
        }
        
        scanner.close();
    }
}
