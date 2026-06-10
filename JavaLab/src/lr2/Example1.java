package lr2;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите размер массива");

        int size = scanner.nextInt();
        System.out.println("Размер массива равен " + size);

        int[] numbers = new int[size];
        Random rnd = new Random();

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rnd.nextInt(200);
            System.out.println("Элемент массива [" + i + "] = " + numbers[i]);
        }

        Arrays.sort(numbers);
        System.out.println("Произведена сортировка массива");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Элемент массива [" + i + "] после сортировки = " + numbers[i]);
        }
    }
}

