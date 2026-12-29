
import java.util.Scanner;

public class primedigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String n = sc.next();

        for (int i = 0; i < n.length(); i++) {

            int digit = n.charAt(i) - '0';

            if (digit == 2 || digit == 3 ||
                digit == 5 || digit == 7) {

                System.out.print(digit + " ");
            }
        }
    }
}
