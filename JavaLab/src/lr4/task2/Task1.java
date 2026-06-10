package lr4.task2;

import java.util.*;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("введите размер массива: ");
            int n = sc.nextInt();

            int[] arr = new int[n];

            System.out.println("введите элементы:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int sum = 0, count = 0;

            for (int num : arr) {
                if (num > 0) {
                    sum += num;
                    count++;
                }
            }

            if (count == 0) {
                throw new ArithmeticException("нет положительных элементов");
            }

            double avg = (double) sum / count;
            System.out.println("мреднее: " + avg);

        } catch (InputMismatchException e) {
            System.out.println("ошибка: введено не число");
        } catch (ArithmeticException e) {
            System.out.println("ошибка: " + e.getMessage());
        } finally {
            System.out.println("программа завершена");
        }
    }
}