package lr1;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите имя:");
        String name = scanner.nextLine();

        System.out.println("Введите возраст:");
        int age = scanner.nextInt();

        System.out.println("Имя: " + name + ", Возраст: " + age);
        scanner.close();
    }
}
