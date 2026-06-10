package lr6.timus;

import java.util.Scanner;

// https://acm.timus.ru/problem.aspx?space=1&num=2012&locale=ru
public class timus_2012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int f = sc.nextInt();
        sc.close();

        int totalTasks = 12;
        int remainingTasks = totalTasks - f;
        int timeNeeded = remainingTasks * 45; // в минутах
        int availableTime = 4 * 60; // оставшиеся 4 часа в минутах

        if (timeNeeded <= availableTime) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}