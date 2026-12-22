
import java.util.Scanner;

public class nextdate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        int daysInMonth = 0;

        // Find number of days in the month
        switch (month) {

            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                daysInMonth = 31;
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                daysInMonth = 30;
                break;

            case 2:

                // Check leap year
                if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                    daysInMonth = 29;
                } else {
                    daysInMonth = 28;
                }
                break;

            default:
                System.out.println("Invalid month.");
                sc.close();
                return;
        }

        // Calculate next date
        if (day < daysInMonth) {
            day++;
        } else {

            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        }

        // Display next date
        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);

        sc.close();
    }
}
