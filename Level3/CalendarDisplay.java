import java.util.Scanner;

public class CalendarDisplay {

    public static int dayOfWeek(int month, int day, int year) {
        int y0 = year - (14 - month) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;
        int d0 = (day + x + (31 * m0) / 12) % 7;
        return d0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter month (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Enter year: ");
        int year = scanner.nextInt();
        
        String[] months = {
            "", "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        };
        
        int[] daysInMonth = {
            0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
        };
        
        boolean isLeapYear = false;
        if (year % 4 == 0) {
            if (year % 100 != 0) {
                isLeapYear = true;
            } else if (year % 400 == 0) {
                isLeapYear = true;
            }
        }
        
        if (month == 2) {
            if (isLeapYear) {
                daysInMonth[2] = 29;
            }
        }
        
        System.out.println("\n   " + months[month] + " " + year);
        System.out.println("Su Mo Tu We Th Fr Sa");
        
        int startDay = dayOfWeek(month, 1, year);
        
        for (int i = 0; i < startDay; i++) {
            System.out.print("   ");
        }
        
        for (int i = 1; i <= daysInMonth[month]; i++) {
            if (i < 10) {
                System.out.print(" " + i + " ");
            } else {
                System.out.print(i + " ");
            }
            if ((i + startDay) % 7 == 0) {
                System.out.println();
            }
        }
        System.out.println();
        scanner.close();
    }
}
