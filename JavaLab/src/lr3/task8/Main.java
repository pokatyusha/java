package lr3.task8;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1 - список цикл");
        System.out.println("2 - список рекурсия");
        int choice = sc.nextInt();

        if (choice == 1) {
            LinkedListLoop list = new LinkedListLoop();

            list.createTail();
            System.out.println("список: " + list);

            list.addFirst(100);
            System.out.println("addFirst: " + list);

            list.addLast(200);
            System.out.println("addLast: " + list);

            list.insert(1, 999);
            System.out.println("insert: " + list);

            list.removeFirst();
            System.out.println("removeFirst: " + list);

            list.removeLast();
            System.out.println("removeLast: " + list);

            list.remove(1);
            System.out.println("remove index: " + list);
        } else {
            LinkedListRec list = new LinkedListRec();

            System.out.println("ввод рекурсией (голова):");
            list.createHeadRec();

            System.out.println("список: " + list.toStringRec());
        }
    }
}
