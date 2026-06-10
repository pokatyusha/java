package lr8.timus;

import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=1483
public class timus_1483 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextLong()) {
            long n = scanner.nextLong();

            long oslikiMin = n - 1;

            long t34Max = (3 * (n - 1)) / 2;

            System.out.println(oslikiMin + " " + t34Max);
        }
    }
}
