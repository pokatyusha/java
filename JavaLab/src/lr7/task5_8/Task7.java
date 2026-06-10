package lr7.task5_8;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите название файла: ");
        String fileName = scanner.nextLine();

        System.out.print("Введите текст для записи: ");
        String text = scanner.nextLine();

        try {
            File file = new File(fileName);

            file.getParentFile().mkdirs();

            FileWriter writer = new FileWriter(file);

            writer.write(text);
            writer.close();

            System.out.println("Записано символов: " + text.length());

        } catch (IOException e) {
            System.out.println("Ошибка при записи в файл: " + e.getMessage());
        }

        scanner.close();
    }
}