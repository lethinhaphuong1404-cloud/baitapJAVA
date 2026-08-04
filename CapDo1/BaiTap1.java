package CapDo1;
import java.util.Scanner;

public class BaiTap1 {

    public static String removeVowels(String str) {

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char c = str.charAt(i);

            if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u'
                    && c != 'A' && c != 'E' && c != 'I' && c != 'O' && c != 'U') {

                result += c;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input: ");
        String input = sc.nextLine();

        System.out.println("Output: " + removeVowels(input));

        sc.close();
    }
}