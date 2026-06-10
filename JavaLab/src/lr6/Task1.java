package lr6;

import java.time.LocalTime;

public class Task1 {
    public static void main(String[] args) {
        Runnable task = () -> {
            long endTime = System.currentTimeMillis() + 10000;

            while (System.currentTimeMillis() < endTime) {
                String threadName = Thread.currentThread().getName();
                LocalTime currentTime = LocalTime.now();

                System.out.println(threadName + " - " + currentTime);

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread thread1 = new Thread(task, "поток №1");
        Thread thread2 = new Thread(task, "поток №2");

        thread1.start();
        thread2.start();
    }
}
