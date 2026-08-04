import java.util.Scanner;

public class Bai2 {

    public static boolean isPalindrome(String str) {

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {

            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Input: ");

        String input = sc.nextLine();

        System.out.println("Output: " + isPalindrome(input));

        sc.close();
    }
}