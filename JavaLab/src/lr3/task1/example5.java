package lr3.task1;

public class example5 {

    static int level = 0;

    public static int fact(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return fact(n - 2) + fact(n - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println("Result = " + fact(5));
    }
}
