import java.util.Scanner;

public class Income_Tax_Progressive_Slab_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income = sc.nextDouble();

        double baseTax = 0.0;

        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
            income = 1200000;
        }
        if (income > 700000) {
            baseTax += (income - 700000) * 0.10;
            income = 700000;
        }
        if (income > 300000) {
            baseTax += (income - 300000) * 0.05;
        }

        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netPay = (income > 1200000 ? 0 : 0);

    }
}
