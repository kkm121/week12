import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of persons: ");
        int numPersons = scanner.nextInt();
        
        double[][] personData = new double[numPersons][3];
        String[] statuses = new String[numPersons];
        
        for (int i = 0; i < numPersons; i++) {
            System.out.print("Enter weight for person " + (i + 1) + " (in kg): ");
            personData[i][0] = scanner.nextDouble();
            System.out.print("Enter height for person " + (i + 1) + " (in meters): ");
            personData[i][1] = scanner.nextDouble();
            
            double weight = personData[i][0];
            double height = personData[i][1];
            double bmi = weight / (height * height);
            personData[i][2] = bmi;
            
            if (bmi < 18.5) {
                statuses[i] = "Underweight";
            } else if (bmi >= 18.5) {
                if (bmi <= 24.9) {
                    statuses[i] = "Normal";
                } else if (bmi >= 25.0) {
                    if (bmi <= 29.9) {
                        statuses[i] = "Overweight";
                    } else {
                        statuses[i] = "Obese";
                    }
                }
            }
        }
        
        System.out.printf("%-10s %-10s %-10s %-15s %-15s\n", "Person", "Weight", "Height", "BMI", "Status");
        for (int i = 0; i < numPersons; i++) {
            System.out.printf("%-10d %-10.2f %-10.2f %-15.2f %-15s\n", (i + 1), personData[i][0], personData[i][1], personData[i][2], statuses[i]);
        }
        
        scanner.close();
    }
}
