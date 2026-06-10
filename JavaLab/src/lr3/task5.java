package lr3;

import java.util.HashMap;
import java.util.Map;

public class task5 {
    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        // кладём 10 пар
        map.put(0, "a");
        map.put(1, "ab");
        map.put(2, "abc");
        map.put(3, "abcd");
        map.put(4, "abcde");
        map.put(5, "abcdef");
        map.put(6, "abcdefg");
        map.put(7, "abcdefgh");
        map.put(8, "abcdefghi");
        map.put(9, "abcdefghij");

        System.out.println("ключ > 5:");
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            if (e.getKey() > 5) {
                System.out.println(e.getValue());
            }
        }

        System.out.print("ключ = 0: ");
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            if (e.getKey() == 0) {
                System.out.print(e.getValue() + ", ");
            }
        }

        int product = 1;
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            if (e.getValue().length() > 5) {
                product *= e.getKey();
            }
        }

        System.out.println("\nпроизведение ключей строк длиннее 5: " + product);
    }
}
