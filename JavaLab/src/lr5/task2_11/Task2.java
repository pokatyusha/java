package lr5.task2_11;
import java.util.Arrays;
public class Task2 {
    public static int[] getEvenNumbers(int[] arr) {
        return Arrays.stream(arr)
                .filter(n -> n % 2 == 0)
                .toArray();
    }

    public static void main(String[] args) {
        int[] input = {16, 56, 87, 33, 93, 55};
        int[] result = getEvenNumbers(input);

        System.out.println("четные числа: " + Arrays.toString(result));
    }
}
