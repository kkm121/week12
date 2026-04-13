import java.util.Scanner;

public class NaturalSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number N: ");
        int n = scanner.nextInt();
        
        int sum = 0;
        
        if (n > 0) {
            for (int i = 1; i <= n; i++) {
                sum = sum + i;
            }
            System.out.println("The sum of first " + n + " natural numbers is: " + sum);
        } else {
            System.out.println("The number " + n + " is not a natural number.");
        }
        
        scanner.close();
    }
}
