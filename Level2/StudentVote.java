import java.util.Scanner;

public class StudentVote {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] ages = new int[10];
        
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = scanner.nextInt();
        }
        
        System.out.println("Voting Eligibility Status:");
        
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.out.println("Student " + (i + 1) + " (Age " + ages[i] + "): Invalid age.");
            } else if (ages[i] >= 18) {
                System.out.println("Student " + (i + 1) + " (Age " + ages[i] + "): Can vote.");
            } else {
                System.out.println("Student " + (i + 1) + " (Age " + ages[i] + "): Cannot vote.");
            }
        }
        
        scanner.close();
    }
}
