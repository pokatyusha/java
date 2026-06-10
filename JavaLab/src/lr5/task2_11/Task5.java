package lr5.task2_11;

import java.util.List;
import java.util.stream.Collectors;

public class Task5 {
    public static List<Integer> getSquares(List<Integer> list) {
        return list.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Integer> input = List.of(1, 2, 3, 4);

        List<Integer> result = getSquares(input);
        System.out.println("квадраты: " + result);
    }
}
