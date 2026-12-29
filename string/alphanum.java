
import java.util.Scanner;

public class alphanum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int alpha = 0, num = 0, special = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if ((ch >= 'A' && ch <= 'Z') ||
                (ch >= 'a' && ch <= 'z')) {
                alpha++;
            }
            else if (ch >= '0' && ch <= '9') {
                num++;
            }
            else if (ch != ' ') {
                special++;
            }
        }

        System.out.println("Alphabets: " + alpha);
        System.out.println("Numbers: " + num);
        System.out.println("Specials: " + special);
    }
}
