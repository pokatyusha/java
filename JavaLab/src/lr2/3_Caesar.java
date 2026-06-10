package lr2;

import java.util.Scanner;

class Caesar {
    private static final int TABLE_SIZE = Character.MAX_VALUE + 1;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите текст для шифрования");
            String input = scanner.nextLine();

            System.out.println("Введите ключ");
            int key = Integer.parseInt(scanner.nextLine());

            String encrypted = transform(input, key);
            System.out.println("Текст после преобразования: " + encrypted);

            while (true) {
                System.out.println("Выполнить обратное преобразование? (y/n)");
                String ans = scanner.nextLine();
                if (ans.equalsIgnoreCase("y")) {
                    System.out.println("Текст после преобразования: " + transform(encrypted, -key));
                    break;
                }
                if (ans.equalsIgnoreCase("n")) {
                    System.out.println("До свидания!");
                    break;
                }
                System.out.println("Введите корректный ответ");
            }
        }
    }

    private static String transform(String text, int shift) {
        StringBuilder out = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            int code = (text.charAt(i) + shift) % (Character.MAX_VALUE + 1);
            if (code < 0) code += Character.MAX_VALUE + 1;
            out.append((char) code);
        }
        return out.toString();
    }
}

