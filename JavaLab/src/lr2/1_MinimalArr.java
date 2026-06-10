package lr2;

import java.util.*;

class MinimalArr {
    public static void main(String[] args) {

        Random rng = new Random();
        int[] values = new int[15];

        for (int i = 0; i < values.length; i++) {
            values[i] = rng.nextInt(101) - 50;
        }

        System.out.println("массив: " + Arrays.toString(values));

        int minimum = values[0];
        List<Integer> positions = new ArrayList<>();

        for (int i = 0; i < values.length; i++) {
            if (values[i] < minimum) {
                minimum = values[i];
                positions.clear();
                positions.add(i);
            } else if (values[i] == minimum) {
                positions.add(i);
            }
        }

        System.out.println("мин: " + minimum);
        System.out.println("индексы: " + positions);
    }
}


