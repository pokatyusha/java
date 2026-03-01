package timus;

import java.util.Scanner;

public class Task1264 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt(); // количество чисел
        int m = scanner.nextInt(); // максимальное значение

        // Псевдокод содержит m+1 элемент (0 до m)
        // И таких строк n штук
        System.out.println(n * (m + 1));
        scanner.close();
    }
}