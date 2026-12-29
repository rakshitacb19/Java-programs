import java.util.Scanner;

public class copy {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s1 = sc.nextLine();

        String s2 = "";

        for (int i = 0; i < s1.length(); i++) {
            s2 = s2 + s1.charAt(i);
        }

        System.out.println("Original string: " + s1);
        System.out.println("Copied string: " + s2);
    }
}