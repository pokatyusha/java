package lr3.task1;

public class example3 {
    private static int level = 0;

    public static void m(int x) {
        indent();
        System.out.println("" + x + " -> ");
        level++;
        if (2 * x + 1 < 20) {
            m(2 * x + 1);
        }
        level--;
        indent();
        System.out.println("" + x + "<-");
    }

    public static void indent() {
        for (int i = 0; i < level; i++) {
            System.out.print("");
        }
    }

    public static void main(String[] args) {
        m(1);
    }
}
