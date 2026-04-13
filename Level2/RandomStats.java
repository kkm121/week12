import java.util.Random;

public class RandomStats {
    public static void main(String[] args) {
        Random random = new Random();
        int[] numbers = new int[5];
        
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100) + 1;
        }
        
        System.out.print("Generated values: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
        
        int sum = 0;
        double average;
        
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }
        
        average = (double) sum / numbers.length;
        System.out.println("Average value is: " + average);
        
        int max = numbers[0];
        int min = numbers[0];
        
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        
        System.out.println("Maximum value is: " + max);
        System.out.println("Minimum value is: " + min);
    }
}
