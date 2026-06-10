package lr3.timus;

import java.math.BigInteger;
import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=1243&locale=ru
public class timus_1243 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BigInteger n = new BigInteger(sc.nextLine());

        System.out.println(n.mod(BigInteger.valueOf(7)));
    }
}
