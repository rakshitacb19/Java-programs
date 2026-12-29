import java.util.Scanner;

public class searchmatrix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[3][3];

        System.out.println("Enter matrix elements:");

        // Input matrix
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter key:");
        int key = sc.nextInt();

        boolean found = false;

        // Search element
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {

                if(a[i][j] == key) {
                    found = true;
                    break;
                }
            }
            if(found) {
                break;
            }
        }

        if(found) {
            System.out.println("Found");
        }
        else {
            System.out.println("Not Found");
        }
    }
}