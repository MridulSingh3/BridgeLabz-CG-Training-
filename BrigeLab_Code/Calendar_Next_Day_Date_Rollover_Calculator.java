
import java.util.Scanner;

public class Calendar_Next_Day_Date_Rollover_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int date = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int days = 0;

        boolean isLeapYear = (year % 400 == 0) ||
                (year % 4 == 0 && year % 100 != 0);

        if (month == 2) {
            days = isLeapYear ? 29 : 28;
        } else if (month == 4 || month == 6 ||
                month == 9 || month == 11) {
            days = 30;
        } else {
            days = 31;
        }

        if (date < days) {
            date++;
        } else {
            date = 1;

            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%d%n",
                date, month, year);

        sc.close();
    }
}
