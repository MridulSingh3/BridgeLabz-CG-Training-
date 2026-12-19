import java.util.Scanner;

public class Clock_Angle_Between_Hour_and_Minute_Hands {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String time = sc.next();

        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        double hourAngle = (hour % 12) * 30.0 + minute * 0.5;
        double minuteAngle = minute * 6.0;

        double diff = Math.abs(hourAngle - minuteAngle);
        if (diff > 180.0) {
            diff = 360.0 - diff;
        }

        System.out.printf("Smaller Hand Angle at %s -> %.1f degrees\n", time, diff);
    }
}
