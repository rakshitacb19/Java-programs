import java.util.Scanner;

class factorialsum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 3 numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int f1 = 1, f2 = 1, f3 = 1;

        for (int i = 1; i <= a; i++)
            f1 *= i;

        for (int i = 1; i <= b; i++)
            f2 *= i;

        for (int i = 1; i <= c; i++)
            f3 *= i;

        System.out.println(a + "! + " + b + "! + " + c + "! = " + (f1 + f2 + f3));
    }
}