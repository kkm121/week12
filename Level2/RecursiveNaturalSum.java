import java.util.Scanner;

public class RecursiveNaturalSum {
    
    public static int findSumRecursive(int n) {
        if (n == 0) {
            return 0;
        } else {
            return n + findSumRecursive(n - 1);
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number N: ");
        int n = scanner.nextInt();
        
        int formulaSum = (n * (n + 1)) / 2;
        int recursiveSum = findSumRecursive(n);
        
        System.out.println("Sum using formula is: " + formulaSum);
        System.out.println("Sum using recursion is: " + recursiveSum);
        
        if (formulaSum == recursiveSum) {
            System.out.println("Both methods give the same result.");
        } else {
            System.out.println("Results mismatch.");
        }
        
        scanner.close();
    }
}
