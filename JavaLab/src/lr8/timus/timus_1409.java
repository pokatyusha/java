package lr8.timus;

import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=1409&locale=ru
public class timus_1409 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int garry = scanner.nextInt();
            int larry = scanner.nextInt();

            int garryMissed = larry - 1;
            int larryMissed = garry - 1;

            System.out.println(garryMissed + " " + larryMissed);
        }

        scanner.close();
    }
}
