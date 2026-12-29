import java.util.Scanner;

public class validatetime {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String time = sc.nextLine();

        String[] parts = time.split(":");

        if (parts.length != 2) {
            System.out.println("Invalid Time");
            return;
        }

        try {

            int hour = Integer.parseInt(parts[0]);
            int minute = Integer.parseInt(parts[1]);

            if (hour >= 0 && hour <= 23 &&
                minute >= 0 && minute <= 59) {

                System.out.println("Valid Time");
            }
            else {
                System.out.println("Invalid Time");
            }

        }
        catch (NumberFormatException e) {
            System.out.println("Invalid Time");
        }
    }
}