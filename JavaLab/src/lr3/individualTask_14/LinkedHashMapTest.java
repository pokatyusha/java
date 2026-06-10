package lr3.individualTask_14;

import java.util.Iterator;
import java.util.LinkedHashMap;

public class LinkedHashMapTest {

    private final LinkedHashMap<Integer, Integer> map;
    private final int count;

    public LinkedHashMapTest(int count) {
        this.count = count;
        map = new LinkedHashMap<>();
        for (int i = 0; i < count; i++) {
            map.put(i, i);
        }
    }

    public long put(int value) {
        return TimerUtil.measure(() -> map.put(value, value));
    }

    public long removeFirst() {
        return TimerUtil.measure(() -> {
            Iterator<Integer> it = map.keySet().iterator();
            if (it.hasNext()) {
                it.next();
                it.remove();
            }
        });
    }

    public long removeLast() {
        return TimerUtil.measure(() -> {
            Integer lastKey = null;
            for (Integer key : map.keySet()) {
                lastKey = key;
            }
            map.remove(lastKey);
        });
    }

    public long removeMiddle() {
        int mid = count / 2;
        return TimerUtil.measure(() -> map.remove(mid));
    }

    public long getByKey() {
        int mid = count / 2;
        return TimerUtil.measure(() -> map.get(mid));
    }
}
