package lr3.task8;

import java.util.Scanner;

public class LinkedListRec {

    private Node head;

    public void createHeadRec() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        head = buildHead(n, sc);
    }

    private Node buildHead(int n, Scanner sc) {
        if (n == 0) {
            return null;
        }
        int val = sc.nextInt();
        return new Node(val, buildHead(n - 1, sc));
    }

    public void createTailRec() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        head = buildTail(n, sc);
    }

    private Node buildTail(int n, Scanner sc) {
        if (n == 0) {
            return null;
        }
        Node node = new Node(sc.nextInt(), null);
        node.next = buildTail(n - 1, sc);
        return node;
    }

    public String toStringRec() {
        return collect(head);
    }

    private String collect(Node node) {
        if (node == null) {
            return "";
        }
        return node.value + " " + collect(node.next);
    }
}
