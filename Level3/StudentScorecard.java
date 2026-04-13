import java.util.Scanner;
import java.util.Random;

public class StudentScorecard {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int numStudents = scanner.nextInt();
        
        int[][] marks = new int[numStudents][3];
        double[] percentages = new double[numStudents];
        char[] grades = new char[numStudents];
        String[] results = new String[numStudents];
        
        Random random = new Random();
        
        for (int i = 0; i < numStudents; i++) {
            marks[i][0] = random.nextInt(51) + 50; 
            marks[i][1] = random.nextInt(51) + 50; 
            marks[i][2] = random.nextInt(51) + 50; 
            
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            percentages[i] = total / 3.0;
            
            if (percentages[i] >= 80) {
                grades[i] = 'A';
                results[i] = "Pass";
            } else if (percentages[i] >= 70) {
                grades[i] = 'B';
                results[i] = "Pass";
            } else if (percentages[i] >= 60) {
                grades[i] = 'C';
                results[i] = "Pass";
            } else if (percentages[i] >= 50) {
                grades[i] = 'D';
                results[i] = "Pass";
            } else if (percentages[i] >= 40) {
                grades[i] = 'E';
                results[i] = "Pass";
            } else {
                grades[i] = 'R';
                results[i] = "Fail";
            }
        }
        
        System.out.printf("%-10s %-10s %-10s %-10s %-10s %-15s %-10s %-10s\n", 
            "Student", "Physics", "Chemistry", "Maths", "Total", "Percentage", "Grade", "Result");
            
        for (int i = 0; i < numStudents; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            System.out.printf("%-10d %-10d %-10d %-10d %-10d %-15.2f %-10c %-10s\n", 
                (i + 1), marks[i][0], marks[i][1], marks[i][2], total, percentages[i], grades[i], results[i]);
        }
        
        scanner.close();
    }
}
