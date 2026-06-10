package lr3.timus;
import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=1260&locale=ru
public class timus_1260 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();

        if (N == 1) {
            System.out.println(1);
            return;
        }
        if (N == 2) {
            System.out.println(1);
            return;
        }
        if (N == 3) {
            System.out.println(2);
            return;
        }

        long[] dp = new long[N + 1];

        dp[1] = 1;
        dp[2] = 1;
        dp[3] = 2;

        for (int i = 4; i <= N; i++) {
            dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3];
        }

        System.out.println(dp[N]);
    }
}