import java.util.Scanner;

public class Train_Arrival_Time_Calculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hour = sc.nextInt();
        int minute = sc.nextInt();
        int duration = sc.nextInt();

        int total = hour * 60 + minute + duration;

        int days = total / 1440;

        int remaining = total % 1440;

        int newHour = remaining / 60;
        int newMinute = remaining % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)",
                newHour, newMinute, days);
    }
}
