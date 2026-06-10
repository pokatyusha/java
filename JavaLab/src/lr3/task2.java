package lr3;

import java.util.Scanner;

public class task2 {

    public static String toBinary(int n) {
        if (n == 0) {
            return "";
        }
        return toBinary(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("введите целое число: ");
        int number = scanner.nextInt();

        String result = (number == 0) ? "0" : toBinary(number);

        System.out.println("Число" + number + " в двоичной системе счисления: " + result);

        scanner.close();
    }
}
