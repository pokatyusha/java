package lr3.task6;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Linked {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("введите N: ");
        int n = scanner.nextInt();

        List<Integer> people = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            people.add(i);
        }

        int position = 0;
        while (people.size() > 1) {
            position = (position + 1) % people.size();
            people.remove(position);
        }

        System.out.println("остался: " + people.get(0));
    }
}
