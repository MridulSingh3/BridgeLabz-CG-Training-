import java.util.Scanner;

public class Quadratic_Equation_Roots_Nature_and_Value_Finder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double d = b * b - 4 * a * c;

        if (d > 0) {
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("Discriminant: " + String.format("%.2f", d) + " | Nature: Two Real Roots");
            System.out.println("Root 1: " + String.format("%.2f", r1) + " | Root 2: " + String.format("%.2f", r2));
        } else if (d == 0) {
            double r = -b / (2 * a);
            if (r == 0)
                r = 0.0;
            System.out.println("Discriminant: " + String.format("%.2f", d) + " | Nature: One Repeated Root");
            System.out.println("Root: " + String.format("%.2f", r));
        } else {
            System.out.println("Discriminant: " + String.format("%.2f", d) + " | Nature: Complex (No Real Roots)");
        }
    }
}
