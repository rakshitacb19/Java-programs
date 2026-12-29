import java.util.Scanner;

public class search {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        System.out.print("Enter a character to search: ");
        char ch = sc.next().charAt(0);

        int flag = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == ch) {
                flag = 1;
                break;
            }
        }

        if (flag == 1) {
            System.out.println("Character found");
        } else {
            System.out.println("Character not found");
        }
    }
}