package lr5.task2_11;

import java.util.List;
import java.util.stream.Collectors;

public class Task8 {
    public static List<String> filterByLength(List<String> list, int minLength) {
        return list.stream()
                .filter(s -> s.length() > minLength)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> input = List.of("hi", "hello", "java", "stream");

        List<String> result = filterByLength(input, 4);
        System.out.println("длина > 4: " + result);
    }
}
