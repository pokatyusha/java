package lr3.task7;

public class HeadList {
    public static void main(String[] args) {
        Node head = null;

        for (int i = 9; i >= 0; i--) {
            head = new Node(i, head);
        }

        Node cur = head;
        while (cur != null) {
            System.out.print(" " + cur.value);
            cur = cur.next;
        }
    }
}
