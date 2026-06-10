package lr6.timus;

import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=1924
public class timus_1924 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n % 4 == 0 || n % 4 == 2) {
            System.out.println("black");
        } else {
            System.out.println("grimy");
        }
    }
}