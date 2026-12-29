
import java.util.Scanner;

public class substring {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = "Java program is easy programming language to programme";
        String sub = "programm";

        if (s.contains(sub)) {
            System.out.println("Substring found");
        } else {
            System.out.println("Substring not found");
        }
    }
}
