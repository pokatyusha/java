package lr3.individualTask_14;

import java.util.ArrayList;

public class ArrayListTest {

    private final ArrayList<Integer> list;
    private final int count;

    public ArrayListTest(int count) {
        this.count = count;
        list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(i);
        }
    }

    public long addFirst(int value) {
        return TimerUtil.measure(() -> list.add(0, value));
    }

    public long addLast(int value) {
        return TimerUtil.measure(() -> list.add(value));
    }

    public long addMiddle(int value) {
        return TimerUtil.measure(() -> list.add(count / 2, value));
    }

    public long removeFirst() {
        return TimerUtil.measure(() -> list.remove(0));
    }

    public long removeLast() {
        return TimerUtil.measure(() -> list.remove(list.size() - 1));
    }

    public long removeMiddle() {
        return TimerUtil.measure(() -> list.remove(count / 2));
    }

    public long getByIndex() {
        return TimerUtil.measure(() -> list.get(count / 2));
    }
}
