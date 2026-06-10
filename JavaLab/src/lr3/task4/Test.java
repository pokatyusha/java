package lr3.task4;

public class Test { // главный класс
    public static void main(String[] args) {
        Node n0 = new Node(0, null);
        Node n1 = new Node(1, null);
        Node n2 = new Node(2, null);
        Node n3 = new Node(3, null);

        n0.next = n1;
        n1.next = n2;
        n2.next = n3;

        Node ref = n0;
        while (ref != null) {
            System.out.print(" " + ref.value);
            ref = ref.next;
        }
    }
}
