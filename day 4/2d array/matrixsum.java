import java.util.Scanner;

public class matrixsum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[2][2];
        int sum = 0;

        System.out.println("Enter matrix elements:");

        
        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                a[i][j] = sc.nextInt();
            }
        }

       
        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                sum = sum + a[i][j];
            }
        }

        System.out.println("Matrix Sum = " + sum);
    }
}