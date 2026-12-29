
import java.util.Scanner;

public class ArrayRotation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter rotation count:");
        int k = sc.nextInt();

        if (k < 0) {
            System.out.println("Invalid rotation count");
            sc.close();
            return;
        }

        k = k % n;

        // Left rotation
        int[] left = arr.clone();

        for (int r = 0; r < k; r++) {

            int temp = left[0];

            for (int i = 0; i < n - 1; i++) {
                left[i] = left[i + 1];
            }

            left[n - 1] = temp;
        }

        System.out.print("Left rotation: ");

        for (int i = 0; i < n; i++) {
            System.out.print(left[i] + " ");
        }

        // Right rotation
        int[] right = arr.clone();

        for (int r = 0; r < k; r++) {

            int temp = right[n - 1];

            for (int i = n - 1; i > 0; i--) {
                right[i] = right[i - 1];
            }

            right[0] = temp;
        }

        System.out.print("\nRight rotation: ");

        for (int i = 0; i < n; i++) {
            System.out.print(right[i] + " ");
        }

        sc.close();
    }
}
