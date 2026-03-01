package lr1;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите день недели:");
        String dayOfWeek = scanner.nextLine();

        System.out.println("Введите месяц:");
        String month = scanner.nextLine();

        System.out.println("Введите дату (число):");
        int date = scanner.nextInt();

        System.out.println("Сегодня: " + dayOfWeek + ", " + date + " " + month);
        scanner.close();
    }
}