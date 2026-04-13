public class NumberCheckerUtility {

    public static boolean isDuckNumber(int number) {
        String strNum = Integer.toString(number);
        if (strNum.startsWith("0")) {
            return false;
        }
        return strNum.contains("0");
    }

    public static boolean isArmstrongNumber(int number) {
        int originalNumber = number;
        int sum = 0;
        while (number > 0) {
            int digit = number % 10;
            sum += (digit * digit * digit);
            number /= 10;
        }
        return sum == originalNumber;
    }

    public static boolean isHarshadNumber(int number) {
        int originalNumber = number;
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return originalNumber % sum == 0;
    }

    public static boolean isPalindromeNumber(int number) {
        int reverse = 0;
        int originalNumber = number;
        while (number != 0) {
            int remainder = number % 10;
            reverse = reverse * 10 + remainder;
            number /= 10;
        }
        return originalNumber == reverse;
    }

    public static boolean isPrimeNumber(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isNeonNumber(int number) {
        int square = number * number;
        int sum = 0;
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        return sum == number;
    }

    public static boolean isSpyNumber(int number) {
        int sum = 0;
        int product = 1;
        while (number > 0) {
            int digit = number % 10;
            sum += digit;
            product *= digit;
            number /= 10;
        }
        return sum == product;
    }

    public static boolean isAutomorphicNumber(int number) {
        int square = number * number;
        String strNum = Integer.toString(number);
        String strSquare = Integer.toString(square);
        return strSquare.endsWith(strNum);
    }

    public static boolean isBuzzNumber(int number) {
        return number % 10 == 7 || number % 7 == 0;
    }

    public static boolean isPerfectNumber(int number) {
        int sum = 0;
        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        return sum == number;
    }

    public static boolean isAbundantNumber(int number) {
        int sum = 0;
        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        return sum > number;
    }

    public static boolean isDeficientNumber(int number) {
        int sum = 0;
        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        return sum < number;
    }

    public static int factorial(int n) {
        if (n == 0 || n == 1) return 1;
        int fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static boolean isStrongNumber(int number) {
        int originalNumber = number;
        int sum = 0;
        while (number > 0) {
            int digit = number % 10;
            sum += factorial(digit);
            number /= 10;
        }
        return sum == originalNumber;
    }

    public static void main(String[] args) {
        System.out.println("204 is Duck Number: " + isDuckNumber(204));
        System.out.println("153 is Armstrong Number: " + isArmstrongNumber(153));
        System.out.println("18 is Harshad Number: " + isHarshadNumber(18));
        System.out.println("121 is Palindrome: " + isPalindromeNumber(121));
        System.out.println("7 is Prime: " + isPrimeNumber(7));
        System.out.println("9 is Neon Number: " + isNeonNumber(9));
        System.out.println("1124 is Spy Number: " + isSpyNumber(1124));
        System.out.println("76 is Automorphic Number: " + isAutomorphicNumber(76));
        System.out.println("49 is Buzz Number: " + isBuzzNumber(49));
        System.out.println("28 is Perfect Number: " + isPerfectNumber(28));
        System.out.println("12 is Abundant Number: " + isAbundantNumber(12));
        System.out.println("15 is Deficient Number: " + isDeficientNumber(15));
        System.out.println("145 is Strong Number: " + isStrongNumber(145));
    }
}
