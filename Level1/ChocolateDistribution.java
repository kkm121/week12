import java.util.Scanner;

public class ChocolateDistribution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of chocolates: ");
        int chocolates = scanner.nextInt();
        System.out.print("Enter the number of children: ");
        int children = scanner.nextInt();
        
        int chocolatesPerChild = chocolates / children;
        int remainingChocolates = chocolates % children;
        
        System.out.println("The number of chocolates each child gets is " + chocolatesPerChild + " and the number of remaining chocolates are " + remainingChocolates);
        
        scanner.close();
    }
}
