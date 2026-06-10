package lr1.timus.task_1206;

import java.math.BigInteger;
import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=1206&locale=ru
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();

        BigInteger ans = BigInteger.valueOf(36);

        ans = ans.multiply(
                BigInteger.valueOf(55).pow(k - 1)
        );

        System.out.println(ans);
    }
}
