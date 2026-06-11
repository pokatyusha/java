package lr3.task1;

public class example5 {

    static int level = 0;

    public static void main(String[] args) {
        int result = fact(5);
        System.out.println("Result = " + result);
    }

    public static int fact(int n) {
        printIndent();
        System.out.println("-> fact(" + n + ")");

        level++;

        int result;
        if (n == 0) {
            result = 0;
        } else if (n == 1) {
            result = 1;
        } else {
            result = fact(n - 2) + fact(n - 1);
        }

        level--;

        printIndent();
        System.out.println("<- fact(" + n + ") = " + result);

        return result;
    }

    static void printIndent() {
        for (int i = 0; i < level; i++) {
            System.out.print("  ");
        }
    }
}
