
import java.util.Scanner;

public class distinctelement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        System.out.println("Enter array size:");
        n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Distinct elements:");

        for(int i = 0; i < n; i++) {

            boolean isDistinct = true;

            for(int j = 0; j < n; j++) {

                if(i != j && arr[i] == arr[j]) {
                    isDistinct = false;
                    break;
                }
            }

            if(isDistinct) {
                System.out.print(arr[i] + " ");
            }
        }

        sc.close();
    }
}
