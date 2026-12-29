
import java.util.Scanner;

public class pangram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        boolean[] alpha = new boolean[26];

        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = Character.toLowerCase(s.charAt(i));

            if (ch >= 'a' && ch <= 'z') {

                int index = ch - 'a';

                if (alpha[index] == false) {
                    alpha[index] = true;
                    count++;
                }
            }
        }

        if (count == 26) {
            System.out.println("Pangram");
        } else {
            System.out.println("Not Pangram");
        }
    }
}
