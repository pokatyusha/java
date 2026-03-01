package timus;

import java.util.Scanner;

public class Task1293 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt(); // количество панелей
        int a = scanner.nextInt(); // ширина
        int b = scanner.nextInt(); // высота

        // На обработку одной стороны панели нужно a*b граммов,
        // а обрабатывать нужно с двух сторон, поэтому умножаем на 2
        int result = n * a * b * 2;

        System.out.println(result);
        scanner.close();
    }
}