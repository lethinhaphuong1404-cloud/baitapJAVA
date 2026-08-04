import java.util.Scanner;

public class Bai3 {

    public static String removeDuplicate(String str) {

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            char c = str.charAt(i);

            if (result.indexOf(c) == -1) {
                result += c;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input: ");

        String input = sc.nextLine();

        System.out.println("Output: " + removeDuplicate(input));

        sc.close();
    }
}