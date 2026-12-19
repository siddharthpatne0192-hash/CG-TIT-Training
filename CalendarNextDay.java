    import java.util.Scanner;

public class CalendarNextDay {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        int daysInMonth;

        // Check valid month
        if (month < 1 || month > 12) {
            System.out.println("Invalid Month");
            return;
        }

        // Calculate days in month
        if (month == 2) {
            if (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0)) {
                daysInMonth = 29;
            } else {
                daysInMonth = 28;
            }
        }
        else if (month == 4 || month == 6 ||
                 month == 9 || month == 11) {
            daysInMonth = 30;
        }
        else {
            daysInMonth = 31;
        }

        // Validate day and year
        if (year < 1 || day < 1 || day > daysInMonth) {
            System.out.println("Invalid Date");
            return;
        }

        // Calculate next date
        if (day < daysInMonth) {
            day++;
        }
        else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            }
            else {
                month++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d",
                          day, month, year);

        sc.close();
    }
}


