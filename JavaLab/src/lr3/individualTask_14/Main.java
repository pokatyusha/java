package lr3.individualTask_14;

// Вариант 14 - 14 * 1 000 000
public class Main {

    public static void main(String[] args) {
        System.out.println("=== ArrayList ===");
        showList(new ArrayListTest(14000000));

        System.out.println("\n=== LinkedHashSet ===");
        showSet(new LinkedHashSetTest(14000000));

        System.out.println("\n=== LinkedHashMap ===");
        showMap(new LinkedHashMapTest(14000000));
    }

    static void showList(ArrayListTest al) {
        System.out.println("Add First: " + TimerUtil.formatNano(al.addFirst(-1)));
        System.out.println("Add Last: " + TimerUtil.formatNano(al.addLast(-1)));
        System.out.println("Add Middle: " + TimerUtil.formatNano(al.addMiddle(-1)));
        System.out.println("Remove First: " + TimerUtil.formatNano(al.removeFirst()));
        System.out.println("Remove Last: " + TimerUtil.formatNano(al.removeLast()));
        System.out.println("Remove Middle: " + TimerUtil.formatNano(al.removeMiddle()));
        System.out.println("Get by Index: " + TimerUtil.formatNano(al.getByIndex()));
    }

    static void showSet(LinkedHashSetTest ls) {
        System.out.println("Add: " + TimerUtil.formatNano(ls.add(-1)));
        System.out.println("Remove First: " + TimerUtil.formatNano(ls.removeFirst()));
        System.out.println("Remove Last: " + TimerUtil.formatNano(ls.removeLast()));
        System.out.println("Remove Middle: " + TimerUtil.formatNano(ls.removeMiddle()));
        System.out.println("Get by Index: " + ls.getByIndex());
    }

    static void showMap(LinkedHashMapTest lm) {
        System.out.println("Put: " + TimerUtil.formatNano(lm.put(-1)));
        System.out.println("Remove First: " + TimerUtil.formatNano(lm.removeFirst()));
        System.out.println("Remove Last: " + TimerUtil.formatNano(lm.removeLast()));
        System.out.println("Remove Middle: " + TimerUtil.formatNano(lm.removeMiddle()));
        System.out.println("Get by Key: " + TimerUtil.formatNano(lm.getByKey()));
    }
}
