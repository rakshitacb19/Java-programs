
import java.util.Scanner;

public class checkelement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, key;
        boolean found = false;

        System.out.println("Enter array size:");
        n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter element to check:");
        key = sc.nextInt();

        for(int i = 0; i < n; i++) {

            if(arr[i] == key) {
                found = true;
                break;
            }
        }

        if(found) {
            System.out.println("Element is present in the array");
        }
        else {
            System.out.println("Element is not present in the array");
        }

        sc.close();
    }
}
