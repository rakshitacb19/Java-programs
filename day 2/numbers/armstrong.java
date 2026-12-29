
import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int temp = n;

        int count = 0;
        int sum = 0;

        // Count the digits
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        // Calculate the power of each digit
        temp = n;

        while (temp > 0) {

            int digit = temp % 10;

            sum = sum + (int)Math.pow(digit, count);

            temp = temp / 10;
        }

        // Compare the sum with original number
        if (sum == original) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }
    }
}
