package lr3;

import java.util.Scanner;

public class task3 {

    public static void readArray(int[] arr, int pos, Scanner scanner) {
        if (pos >= arr.length) {
            return;
        }
        System.out.print("arr[" + pos + "] = ");
        arr[pos] = scanner.nextInt();
        readArray(arr, pos + 1, scanner);
    }

    public static void printArray(int[] arr, int pos) {
        if (pos >= arr.length) {
            return;
        }
        System.out.print(arr[pos] + " ");
        printArray(arr, pos + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("введите размер массива: ");
        int size = scanner.nextInt();

        int[] data = new int[size];

        System.out.println("введите элементы массива: ");
        readArray(data, 0, scanner);

        System.out.println("массив: ");
        printArray(data, 0);

        scanner.close();
    }
}
