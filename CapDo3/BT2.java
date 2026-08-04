import java.util.Scanner;

public class BT2 {

    public static String longestPalindrome(String s) {

        if (s == null || s.length() < 2)
            return s;

        int start = 0;
        int maxLength = 1;

        for (int i = 0; i < s.length(); i++) {

            // Chuỗi lẻ
            int left = i;
            int right = i;

            while (left >= 0 && right < s.length()
                    && s.charAt(left) == s.charAt(right)) {

                if (right - left + 1 > maxLength) {
                    start = left;
                    maxLength = right - left + 1;
                }

                left--;
                right++;
            }

            // Chuỗi chẵn
            left = i;
            right = i + 1;

            while (left >= 0 && right < s.length()
                    && s.charAt(left) == s.charAt(right)) {

                if (right - left + 1 > maxLength) {
                    start = left;
                    maxLength = right - left + 1;
                }

                left--;
                right++;
            }
        }

        return s.substring(start, start + maxLength);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input: ");

        String s = sc.nextLine();

        System.out.println("Output: " + longestPalindrome(s));

        sc.close();
    }
}