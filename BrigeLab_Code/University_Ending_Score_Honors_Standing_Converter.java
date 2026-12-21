import java.util.*;

public class University_Ending_Score_Honors_Standing_Converter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int subject1 = sc.nextInt();
        int subject2 = sc.nextInt();
        int subject3 = sc.nextInt();

        double percentage = (subject1 + subject2 + subject3) / 3.0;
        double honors = percentage / 10.0;

        String result = "";

        if (honors < 4.0 || subject1 < 40 || subject2 < 40 || subject3 < 40) {
            result = "Fail";
        } else if (honors >= 8.5 && subject1 >= 50 && subject2 >= 50 && subject3 >= 50) {
            result = "First Division with Distinction";
        } else if (honors >= 6.0) {
            result = "First Division";
        } else {
            result = "Pass";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n", percentage, honors, result);

        sc.close();
    }
}
