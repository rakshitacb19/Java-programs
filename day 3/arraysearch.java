
import java.util.Scanner;

public class arraysearch {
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

      
        System.out.println("Enter element to search:");
        key = sc.nextInt();

       
        for(int i = 0; i < n; i++) {

            if(arr[i] == key) {
                System.out.println("Element found at index " + i);
                found = true;
                break;
            }
        }

        if(found == false) {
            System.out.println("Element not found");
        }

        sc.close();
    }
}
