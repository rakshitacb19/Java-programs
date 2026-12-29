import java.util.Scanner;

public class oddevenspace {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String n = sc.next();

        System.out.print("Even: ");

        for (int i = 0; i < n.length(); i++) {
            int digit = n.charAt(i) - '0';

            if (digit % 2 == 0) {
                System.out.print(digit + " ");
            }
        }

        System.out.print("\nOdd: ");

        for (int i = 0; i < n.length(); i++) {
            int digit = n.charAt(i) - '0';

            if (digit % 2 != 0) {
                System.out.print(digit + " ");
            }
        }
    }
}