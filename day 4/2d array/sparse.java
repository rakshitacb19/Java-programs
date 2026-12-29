
import java.util.Scanner;

public class sparse{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[3][3];

        int zero = 0;
        int nonzero = 0;

        System.out.println("Enter matrix:");

        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {

                a[i][j] = sc.nextInt();

                if(a[i][j] == 0) {
                    zero++;
                }
                else {
                    nonzero++;
                }
            }
        }

        if(zero > nonzero) {
            System.out.println("Sparse Matrix");
        }
        else {
            System.out.println("Not a Sparse Matrix");
        }
    }
}
