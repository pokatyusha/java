package lr1.timus.task_1014;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=1014&locale=ru
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();

        if (n == 0) {
            System.out.println(10);
            return;
        }

        if (n < 10) {
            System.out.println(n);
            return;
        }

        ArrayList<Integer> digits = new ArrayList<>();

        for (int d = 9; d >= 2; d--) {
            while (n % d == 0) {
                digits.add(d);
                n /= d;
            }
        }

        if (n != 1) {
            System.out.println(-1);
            return;
        }

        Collections.sort(digits);

        StringBuilder ans = new StringBuilder();

        for (int x : digits) {
            ans.append(x);
        }

        System.out.println(ans);
    }
}
