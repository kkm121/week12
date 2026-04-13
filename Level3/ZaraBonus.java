import java.util.Scanner;
import java.util.Random;

public class ZaraBonus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        double[][] salariesAndYears = new double[10][2];
        double[][] updatedSalariesAndBonus = new double[10][2];
        
        for (int i = 0; i < 10; i++) {
            salariesAndYears[i][0] = random.nextInt(90000) + 10000;
            salariesAndYears[i][1] = random.nextInt(10) + 1;
        }
        
        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;
        
        for (int i = 0; i < 10; i++) {
            double salary = salariesAndYears[i][0];
            double years = salariesAndYears[i][1];
            double bonus = 0;
            
            if (years > 5) {
                bonus = salary * 0.05;
            } else {
                bonus = salary * 0.02;
            }
            
            updatedSalariesAndBonus[i][0] = salary + bonus;
            updatedSalariesAndBonus[i][1] = bonus;
            
            totalBonus = totalBonus + bonus;
            totalOldSalary = totalOldSalary + salary;
            totalNewSalary = totalNewSalary + updatedSalariesAndBonus[i][0];
        }
        
        System.out.printf("%-10s %-12s %-10s %-12s %-12s\n", "Employee", "Old Salary", "Years", "Bonus", "New Salary");
        for (int i = 0; i < 10; i++) {
            System.out.printf("%-10d %-12.2f %-10.0f %-12.2f %-12.2f\n", 
                (i + 1), salariesAndYears[i][0], salariesAndYears[i][1], 
                updatedSalariesAndBonus[i][1], updatedSalariesAndBonus[i][0]);
        }
        
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-10s %-12.2f %-10s %-12.2f %-12.2f\n", "Total", totalOldSalary, "", totalBonus, totalNewSalary);
        
        scanner.close();
    }
}
