import util.*;

class MyLinkedList0707_2 {
    private int[] e = new int[1010];
    private int[] ne = new int[1010];
    private int head = -1;
    private int idx;
    private int cnt;

    public MyLinkedList0707_2() {
    }

    public int get(int index) {
        if (index < 0 || index >= cnt) {
            return -1;
        }
        int i = head;
        while (index-- > 0) {
            i = ne[i];
        }
        return e[i];
    }

    public void addAtHead(int val) {
        e[idx] = val;
        ne[idx] = head;
        head = idx++;
        ++cnt;
    }

    public void addAtTail(int val) {
        addAtIndex(cnt, val);
    }

    public void addAtIndex(int index, int val) {
        if (index > cnt) {
            return;
        }
        if (index <= 0) {
            addAtHead(val);
            return;
        }
        int i = head;
        while (--index > 0) {
            i = ne[i];
        }
        e[idx] = val;
        ne[idx] = ne[i];
        ne[i] = idx++;
        ++cnt;
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index >= cnt) {
            return;
        }
        --cnt;
        if (index == 0) {
            head = ne[head];
            return;
        }
        int i = head;
        while (--index > 0) {
            i = ne[i];
        }
        ne[i] = ne[ne[i]];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MyLinkedList\", \"addAtHead\", \"addAtTail\", \"addAtIndex\", \"get\", \"deleteAtIndex\", \"get\"] [[], [1], [3], [1, 2], [1], [1], [1]]");
        try {
            MyLinkedList0707_2 _o = new MyLinkedList0707_2();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.addAtHead(1);
            _r.add("null");
            _o.addAtTail(3);
            _r.add("null");
            _o.addAtIndex(1, 2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get(1)));
            _o.deleteAtIndex(1);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.get(1)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, null, 2, null, 3]");
        System.out.println();
    }
}

/**
 * Your MyLinkedList0707_2 object will be instantiated and called as such:
 * MyLinkedList0707_2 obj = new MyLinkedList0707_2();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */