import java.util.Scanner;

public class Three_Factor_Loan_Approval_Risk_Tier_Screener {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int Credit_Score = sc.nextInt();
        int Annual_Income = sc.nextInt();
        double Debt_Ratio = sc.nextDouble();

        if (Credit_Score < 600) {
            System.out.println("Rejected");
        } else if (Credit_Score >= 750 && Debt_Ratio <= 40) {
            System.out.println("Loan Decision: Approved(Prime)");
        } else if (Credit_Score >= 750 && Debt_Ratio <= 40) {
            System.out.println("Loan Decision: Approved(Prime)");
        } else if (Credit_Score >= 600 && Credit_Score <= 749 && Debt_Ratio <= 35 && Annual_Income >= 400000) {
            System.out.println("Loan Approved (Standard 11.5%)");
        } else {
            System.out.println("Manual Review");
        }
    }
}
