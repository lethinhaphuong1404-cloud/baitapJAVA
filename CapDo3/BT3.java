import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BT3 {

    public static String minWindow(String s, String t) {

        if (s.length() < t.length())
            return "";

        Map<Character, Integer> need = new HashMap<>();

        for (char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int count = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        Map<Character, Integer> window = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);

            window.put(c, window.getOrDefault(c, 0) + 1);

            if (need.containsKey(c)
                    && window.get(c).intValue() <= need.get(c).intValue()) {

                count++;
            }

            while (count == t.length()) {

                if (right - left + 1 < minLen) {

                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);

                window.put(leftChar, window.get(leftChar) - 1);

                if (need.containsKey(leftChar)
                        && window.get(leftChar) < need.get(leftChar)) {

                    count--;
                }

                left++;
            }
        }

        if (minLen == Integer.MAX_VALUE)
            return "";

        return s.substring(start, start + minLen);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập chuỗi s: ");
        String s = sc.nextLine();

        System.out.print("Nhập chuỗi t: ");
        String t = sc.nextLine();

        System.out.println("Output: " + minWindow(s, t));

        sc.close();
    }
}