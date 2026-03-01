package timus;

import java.util.Scanner;

public class Task2012 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int f = scanner.nextInt(); // сколько задач уже решено

        // Всего задач 12, осталось решить 12-f задач
        // На оставшиеся задачи есть 4 часа (240 минут)
        // На одну задачу нужно 45 минут
        // Значит за 4 часа можно решить максимум 240/45 = 5 задач

        if (12 - f <= 5) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
        scanner.close();
    }
}