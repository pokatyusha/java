package lr7.task9_timus;

import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=1404&locale=ru
public class timus_1404 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int n = s.length();

        int[] enc = new int[n];
        int[] orig = new int[n];

        for (int i = 0; i < n; i++) {
            enc[i] = s.charAt(i) - 'a';
        }

        orig[0] = (enc[0] - 5 + 26) % 26;

        for (int i = 1; i < n; i++) {
            orig[i] = (enc[i] - enc[i - 1] + 26) % 26;
        }

        StringBuilder ans = new StringBuilder();

        for (int x : orig) {
            ans.append((char) ('a' + x));
        }

        System.out.println(ans);
    }
}
