package lr7.task9_timus;

import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=1349&locale=ru
public class timus_1349 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        if (n == 0) {
            System.out.println(-1);
            return;
        }

        boolean found = false;

        outer:
        for (int a = 1; a <= 100; a++) {
            for (int b = a; b <= 100; b++) {
                for (int c = 1; c <= 100; c++) {
                    long left = pow(a, n) + pow(b, n);
                    long right = pow(c, n);
                    if (left == right) {
                        System.out.println(a + " " + b + " " + c);
                        found = true;
                        break outer;
                    }
                }
            }
        }

        if (!found) System.out.println(-1);
    }

    private static long pow(int base, int exp) {
        long result = 1;
        for (int i = 0; i < exp; i++) result *= base;
        return result;
    }
}
