package lr4.task2;

import java.util.*;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("введите размер массива: ");
            int n = sc.nextInt();

            byte[] arr = new byte[n];

            System.out.println("введите элементы:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextByte();
            }

            int sum = 0;

            for (byte num : arr) {
                sum += num;
                if (sum > Byte.MAX_VALUE || sum < Byte.MIN_VALUE) {
                    throw new ArithmeticException("переполнение byte");
                }
            }

            System.out.println("сумма: " + sum);

        } catch (InputMismatchException e) {
            System.out.println("ошибка: неверный ввод");
        } catch (ArithmeticException e) {
            System.out.println("ошибка: " + e.getMessage());
        } finally {
            System.out.println("программа завершена");
        }
    }
}