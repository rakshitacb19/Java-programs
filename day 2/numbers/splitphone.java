import java.util.Scanner;

public class splitphone {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String number = sc.next();

        if (number.length() == 10) {

            String first = number.substring(0, 3);
            String second = number.substring(3, 6);
            String third = number.substring(6, 10);

            System.out.println(first + "-" + second + "-" + third);

        } else {
            System.out.println("Invalid Phone Number");
        }
    }
}