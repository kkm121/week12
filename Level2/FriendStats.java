import java.util.Scanner;

public class FriendStats {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[] ages = new int[3];
        double[] heights = new double[3];
        String[] names = {"Amar", "Akbar", "Anthony"};
        
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter age for " + names[i] + ": ");
            ages[i] = scanner.nextInt();
            System.out.print("Enter height for " + names[i] + ": ");
            heights[i] = scanner.nextDouble();
        }
        
        int youngestIdx = 0;
        int tallestIdx = 0;
        
        for (int i = 1; i < 3; i++) {
            if (ages[i] < ages[youngestIdx]) {
                youngestIdx = i;
            }
            if (heights[i] > heights[tallestIdx]) {
                tallestIdx = i;
            }
        }
        
        System.out.println("Youngest friend is: " + names[youngestIdx]);
        System.out.println("Tallest friend is: " + names[tallestIdx]);
        
        scanner.close();
    }
}
