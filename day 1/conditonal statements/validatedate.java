import java.util.Scanner;

public class validatedate {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String date = sc.nextLine();

        String[] parts = date.split("/");

        if (parts.length != 3) {
            System.out.println("Invalid Date");
            return;
        }

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        int maxDays = 0;

        if (month < 1 || month > 12 || year <= 0) {
            System.out.println("Invalid Date");
            return;
        }

        if (month == 2) {

            if (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0)) {

                maxDays = 29;
            }
            else {
                maxDays = 28;
            }
        }
        else if (month == 4 || month == 6 ||
                 month == 9 || month == 11) {

            maxDays = 30;
        }
        else {
            maxDays = 31;
        }

        if (day >= 1 && day <= maxDays) {
            System.out.println("Valid Date");
        }
        else {
            System.out.println("Invalid Date");
        }
    }
}