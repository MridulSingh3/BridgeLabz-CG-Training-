import java.util.Scanner;

public class Hotel_Room_Tariff_With_Season_Weekend_Breakfast_Rules {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = 'D';
        int nights = 3;

        boolean peak = true;
        boolean weekend = true;
        boolean breakfast = true;

        double base = 0;

        if (room == 'S') {
            base = 2500;
        } else if (room == 'D') {
            base = 4000;
        } else if (room == 'U') {
            base = 7000;
        }

        if (peak) {
            base = base + (base * 0.25);
        }

        if (weekend) {
            base += 500;
        }

        if (breakfast) {
            base += 350;
        }

        double total = base * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", base);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);
    }
}
