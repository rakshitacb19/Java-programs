
import java.util.Scanner;

public class adjacency {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[4][4];

        System.out.println("Enter number of edges:");
        int edges = sc.nextInt();

        System.out.println("Enter connected vertices:");

        for(int i = 0; i < edges; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            a[u][v] = 1;
            a[v][u] = 1;
        }

        System.out.println("Adjacency Matrix:");

        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
