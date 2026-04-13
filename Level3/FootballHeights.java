import java.util.Random;

public class FootballHeights {
    public static void main(String[] args) {
        Random random = new Random();
        int[] heights = new int[11];
        
        System.out.print("Heights of players (in cm): ");
        for (int i = 0; i < heights.length; i++) {
            heights[i] = random.nextInt(100) + 150;
            System.out.print(heights[i] + " ");
        }
        System.out.println();
        
        int sum = 0;
        for (int i = 0; i < heights.length; i++) {
            sum = sum + heights[i];
        }
        
        double meanHeight = (double) sum / heights.length;
        int shortest = heights[0];
        int tallest = heights[0];
        
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] < shortest) {
                shortest = heights[i];
            }
            if (heights[i] > tallest) {
                tallest = heights[i];
            }
        }
        
        System.out.println("Mean height: " + meanHeight + " cm");
        System.out.println("Shortest height: " + shortest + " cm");
        System.out.println("Tallest height: " + tallest + " cm");
    }
}
