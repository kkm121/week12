import java.util.Scanner;

public class AthleteRounds {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the length of the triangular park side 1 (in meters): ");
        double side1 = scanner.nextDouble();
        System.out.print("Enter the length of the triangular park side 2 (in meters): ");
        double side2 = scanner.nextDouble();
        System.out.print("Enter the length of the triangular park side 3 (in meters): ");
        double side3 = scanner.nextDouble();
        
        double perimeter = side1 + side2 + side3;
        double targetDistance = 5000.0;
        double roundsToRun = targetDistance / perimeter;
        long fullRounds = Math.round(roundsToRun);
        
        System.out.println("Rounds needed to complete 5 km: " + fullRounds);
        scanner.close();
    }
}
