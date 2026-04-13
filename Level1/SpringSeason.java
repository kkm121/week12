import java.util.Scanner;

public class SpringSeason {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter month (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Enter day: ");
        int day = scanner.nextInt();
        
        boolean isSpring = false;
        
        if (month == 3) {
            if (day >= 20) {
                if (day <= 31) {
                    isSpring = true;
                }
            }
        } else if (month == 4) {
            if (day >= 1) {
                if (day <= 30) {
                    isSpring = true;
                }
            }
        } else if (month == 5) {
            if (day >= 1) {
                if (day <= 31) {
                    isSpring = true;
                }
            }
        } else if (month == 6) {
            if (day >= 1) {
                if (day <= 20) {
                    isSpring = true;
                }
            }
        }
        
        if (isSpring) {
            System.out.println("It is a Spring Season.");
        } else {
            System.out.println("It is NOT a Spring Season.");
        }
        
        scanner.close();
    }
}
