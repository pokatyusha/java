package lr3.task7;

public class TailList {
    public static void main(String[] args) {
        Node head = null;
        Node tail = null;

        for (int i = 0; i < 10; i++) {
            Node node = new Node(i, null);

            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }

        Node cur = head;
        while (cur != null) {
            System.out.print(" " + cur.value);
            cur = cur.next;
        }
    }
}
