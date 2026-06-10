package lr3.individualTask_14;

public class TimerUtil {

    @FunctionalInterface
    public interface Task {
        void execute();
    }

    public static long measure(Task task) {
        long t0 = System.nanoTime();
        task.execute();
        return System.nanoTime() - t0;
    }

    public static String formatNano(long nano) {
        return String.format("%.3f ms", nano / 1000000.0);
    }
}
