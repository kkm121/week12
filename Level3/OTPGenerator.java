import java.util.Random;

public class OTPGenerator {
    public static void main(String[] args) {
        Random random = new Random();
        int[] otps = new int[10];
        
        System.out.println("Generated 6-digit OTPs:");
        for (int i = 0; i < otps.length; i++) {
            otps[i] = random.nextInt(900000) + 100000;
            System.out.println("OTP " + (i + 1) + ": " + otps[i]);
        }
    }
}
