package lr3.task8;

import java.util.Scanner;

public class LinkedListLoop {

    private Node head;

    public void createHead() {
        Scanner sc = new Scanner(System.in);
        System.out.print("количество элементов: ");
        int n = sc.nextInt();

        head = null;
        for (int i = 0; i < n; i++) {
            head = new Node(sc.nextInt(), head);
        }
    }

    public void createTail() {
        Scanner sc = new Scanner(System.in);
        System.out.print("количество элементов: ");
        int n = sc.nextInt();

        head = null;
        Node tail = null;
        for (int i = 0; i < n; i++) {
            Node node = new Node(sc.nextInt(), null);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Node cur = head; cur != null; cur = cur.next) {
            sb.append(cur.value).append(" ");
        }
        return sb.toString();
    }

    public void addFirst(int val) {
        head = new Node(val, head);
    }

    public void addLast(int val) {
        Node node = new Node(val, null);
        if (head == null) {
            head = node;
            return;
        }
        Node cur = head;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = node;
    }

    public void insert(int index, int val) {
        if (index == 0) {
            addFirst(val);
            return;
        }
        Node cur = head;
        for (int i = 0; i < index - 1 && cur != null; i++) {
            cur = cur.next;
        }
        if (cur != null) {
            cur.next = new Node(val, cur.next);
        }
    }

    public void removeFirst() {
        if (head != null) {
            head = head.next;
        }
    }

    public void removeLast() {
        if (head == null) {
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node cur = head;
        while (cur.next.next != null) {
            cur = cur.next;
        }
        cur.next = null;
    }

    public void remove(int index) {
        if (index == 0) {
            removeFirst();
            return;
        }
        Node cur = head;
        for (int i = 0; i < index - 1 && cur != null; i++) {
            cur = cur.next;
        }
        if (cur != null && cur.next != null) {
            cur.next = cur.next.next;
        }
    }
}
