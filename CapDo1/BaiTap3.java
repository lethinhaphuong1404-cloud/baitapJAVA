package CapDo1;
import java.util.Scanner;

public class BaiTap3 {

    public static int sumEven(int n) {

        int sum = 0;

        for (int i = 0; i <= n; i++) {

            if (i % 2 == 0) {
                sum += i;
            }
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input: ");

        int n = sc.nextInt();

        System.out.println("Output = " + sumEven(n));

        sc.close();
    }
}