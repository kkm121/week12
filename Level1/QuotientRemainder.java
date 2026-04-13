import java.util.Scanner;

public class QuotientRemainder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number: ");
        int number = scanner.nextInt();
        System.out.print("Enter the divisor: ");
        int divisor = scanner.nextInt();
        
        int quotient = number / divisor;
        int remainder = number % divisor;
        
        System.out.println("The Quotient is: " + quotient + " and Reminder is: " + remainder);
        
        scanner.close();
    }
}
