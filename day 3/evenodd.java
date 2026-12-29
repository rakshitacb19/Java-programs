
import java.util.Scanner;

public class evenodd {

    static void separateEvenOdd(int[] arr, int n) {

        System.out.print("Even numbers: ");

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }

        System.out.println();

        System.out.print("Odd numbers: ");

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 != 0) {
                System.out.print(arr[i] + " ");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        separateEvenOdd(arr, n);

        sc.close();
    }
}
