package lr1;

import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число:");
        int n = scanner.nextInt();

        int first = n - 1;
        int second = n;
        int third = n + 1;
        int sum = first + second + third;
        int fourth = sum * sum;

        System.out.println("Числа: " + first + ", " + second + ", " + third);
        System.out.println("Квадрат суммы: " + fourth);
        scanner.close();
    }
}