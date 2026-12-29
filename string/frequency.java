import java.util.Scanner;

public class frequency{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int[] visited = new int[s.length()];

        for (int i = 0; i < s.length(); i++) {

            if (visited[i] == 1) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < s.length(); j++) {

                if (s.charAt(i) == s.charAt(j)) {
                    count++;
                    visited[j] = 1;
                }
            }

            System.out.println(s.charAt(i) + " = " + count);
        }
    }
}