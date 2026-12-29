
import java.util.Scanner;

public class arrayproduct
 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, product = 1;

        System.out.println("Enter array size:");
        n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++) {
            product = product * arr[i];
        }

        System.out.println("Product of array elements = " + product);

        sc.close();
    }
}
