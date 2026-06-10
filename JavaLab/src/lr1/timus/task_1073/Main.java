package lr1.timus.task_1073;

import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=1073&locale=ru
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] dp = new int[n + 1];

        // Инициализация: максимальное количество участков = n (все квадраты 1×1)
        for (int i = 1; i <= n; i++) {
            dp[i] = i;
        }

        // Динамическое программирование
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j * j <= i; j++) {
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }

        System.out.println(dp[n]);
    }
}
