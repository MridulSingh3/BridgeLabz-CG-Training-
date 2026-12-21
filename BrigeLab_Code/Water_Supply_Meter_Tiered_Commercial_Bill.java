import java.util.Scanner;

public class Water_Supply_Meter_Tiered_Commercial_Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double usage = 65;
        double bill = 0;

        if (usage <= 20) {
            bill = usage * 15;
        } else if (usage <= 50) {
            bill = (20 * 15) + (usage - 20) * 28;
        } else {
            bill = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        if (usage < 15) {
            bill -= 100;
        } else if (usage > 60) {
            bill += bill * 0.12;
        }

        System.out.printf("Total Water Bill: Rs %.2f", bill);
    }
}
