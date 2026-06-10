package lr3.individualTask_14;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetTest {

    private final LinkedHashSet<Integer> set;
    private final int count;

    public LinkedHashSetTest(int count) {
        this.count = count;
        set = new LinkedHashSet<>();
        for (int i = 0; i < count; i++) {
            set.add(i);
        }
    }

    public long add(int value) {
        return TimerUtil.measure(() -> set.add(value));
    }

    public long removeFirst() {
        return TimerUtil.measure(() -> {
            Iterator<Integer> it = set.iterator();
            if (it.hasNext()) {
                it.next();
                it.remove();
            }
        });
    }

    public long removeLast() {
        return TimerUtil.measure(() -> {
            Integer last = null;
            for (Integer x : set) {
                last = x;
            }
            set.remove(last);
        });
    }

    public long removeMiddle() {
        int mid = count / 2;
        return TimerUtil.measure(() -> set.remove(mid));
    }

    public String getByIndex() {
        return "N/A";
    }
}
