import java.util.Scanner;

public class Handshakes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int students = scanner.nextInt();
        
        int totalHandshakes = (students * (students - 1)) / 2;
        
        System.out.println("The maximum number of handshakes is: " + totalHandshakes);
        scanner.close();
    }
}
