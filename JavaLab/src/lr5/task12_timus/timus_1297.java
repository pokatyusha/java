package lr5.task12_timus;

import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=1297&locale=ru
public class timus_1297 {

    private static String expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return s.substring(left + 1, right);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        sc.close();

        String longest = "";

        for (int i = 0; i < input.length(); i++) {

            String odd = expandAroundCenter(input, i, i);
            if (odd.length() > longest.length()) {
                longest = odd;
            }

            String even = expandAroundCenter(input, i, i + 1);
            if (even.length() > longest.length()) {
                longest = even;
            }
        }

        System.out.println(longest);
    }
}
