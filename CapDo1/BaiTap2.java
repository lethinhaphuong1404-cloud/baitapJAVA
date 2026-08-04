package CapDo1;
import java.util.Scanner;

public class BaiTap2 {

    public static int secondLargest(int[] arr) {

        if (arr.length < 2) {
            return Integer.MIN_VALUE;
        }

        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {

            if (num > max) {
                second = max;
                max = num;
            } else if (num > second && num != max) {
                second = num;
            }
        }

        return second;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Input:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = secondLargest(arr);

        if (result == Integer.MIN_VALUE) {
            System.out.println("Integer.MIN_VALUE");
        } else {
            System.out.println("Output: " + result);
        }

        sc.close();
    }
}