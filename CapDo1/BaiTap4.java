package CapDo1;
import java.util.Scanner;

public class BaiTap4 {

    public static int countWords(String str) {

        str = str.trim();

        if (str.isEmpty()) {
            return 0;
        }

        String[] words = str.split("\\s+");

        return words.length;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input: ");
        String input = sc.nextLine();

        int result = countWords(input);

        System.out.println("Output: " + result);

        sc.close();
    }
}