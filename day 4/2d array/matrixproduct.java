import java.util.Scanner;

public class matrixproduct {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[2][2];
        int product = 1;

        System.out.println("Enter matrix elements:");

        
        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                a[i][j] = sc.nextInt();
            }
        }

       
        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                product = product * a[i][j];
            }
        }

        System.out.println("Matrix Product = " + product);
    }
}