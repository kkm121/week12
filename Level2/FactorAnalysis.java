import java.util.Scanner;

public class FactorAnalysis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to find its factors: ");
        int num = scanner.nextInt();
        
        int count = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }
        
        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                factors[index] = i;
                index++;
            }
        }
        
        int sum = 0;
        long product = 1;
        int sumOfSquares = 0;
        
        for (int i = 0; i < factors.length; i++) {
            sum = sum + factors[i];
            product = product * factors[i];
            sumOfSquares = sumOfSquares + (factors[i] * factors[i]);
        }
        
        System.out.println("Sum of factors: " + sum);
        System.out.println("Product of factors: " + product);
        System.out.println("Sum of squares of factors: " + sumOfSquares);
        
        scanner.close();
    }
}
