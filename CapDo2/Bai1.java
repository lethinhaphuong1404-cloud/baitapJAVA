import java.util.Scanner;

public class Bai1 {

    public static double calculateTax(double income) {

        double tax = 0;

        if (income <= 5_000_000) {
            tax = income * 0.05;
        } else if (income <= 10_000_000) {
            tax = income * 0.10;
        } else if (income <= 18_000_000) {
            tax = income * 0.15;
        } else if (income <= 32_000_000) {
            tax = income * 0.20;
        } else if (income <= 52_000_000) {
            tax = income * 0.25;
        } else if (income <= 80_000_000) {
            tax = income * 0.30;
        } else {
            tax = income * 0.35;
        }

        return tax;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập thu nhập hàng năm: ");

        double income = sc.nextDouble();

        double tax = calculateTax(income);

        System.out.printf("Thuế phải trả: %.0f đồng", tax);

        sc.close();
    }
}