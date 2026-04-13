import java.util.Scanner;

public class EuclideanLine {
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
        
        double xDiffSquare = Math.pow(x2 - x1, 2);
        double yDiffSquare = Math.pow(y2 - y1, 2);
        double distance = Math.sqrt(xDiffSquare + yDiffSquare);
        
        double m = (y2 - y1) / (x2 - x1);
        double c = y1 - m * x1;
        
        System.out.println("The Euclidean distance is: " + distance);
        System.out.println("The equation of the line is: y = " + m + "x + " + c);
        
        scanner.close();
    }
}
