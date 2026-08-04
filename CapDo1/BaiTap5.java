package CapDo1;
import java.util.Scanner;

public class BaiTap5 {

    public static String firstLetters(String str) {

        str = str.trim();

        if (str.isEmpty()) {
            return "";
        }

        String[] words = str.split("\\s+");

        String result = "";

        for (int i = 0; i < words.length; i++) {

            result += Character.toUpperCase(words[i].charAt(0));

            if (i < words.length - 1) {
                result += " ";
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input: ");
        String input = sc.nextLine();

        System.out.println("Output: " + firstLetters(input));

        sc.close();
    }
}