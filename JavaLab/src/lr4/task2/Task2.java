package lr4.task2;

import java.util.*;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        try {
            System.out.print("введите номер столбца: ");
            int col = sc.nextInt();

            for (int i = 0; i < matrix.length; i++) {
                System.out.println(matrix[i][col]);
            }

        } catch (InputMismatchException e) {
            System.out.println("ошибка: введено не число");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ошибка: столбца с таким номером нет");
        } finally {
            System.out.println("программа завершена");
        }
    }
}