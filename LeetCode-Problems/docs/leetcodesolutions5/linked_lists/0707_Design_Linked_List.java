import util.*;

class MyLinkedList0707 {
    private ListNode dummy = new ListNode();
    private int cnt;

    public MyLinkedList0707() {
    }

    public int get(int index) {
        if (index < 0 || index >= cnt) {
            return -1;
        }
        var cur = dummy.next;
        while (index-- > 0) {
            cur = cur.next;
        }
        return cur.val;
    }

    public void addAtHead(int val) {
        addAtIndex(0, val);
    }

    public void addAtTail(int val) {
        addAtIndex(cnt, val);
    }

    public void addAtIndex(int index, int val) {
        if (index > cnt) {
            return;
        }
        var pre = dummy;
        while (index-- > 0) {
            pre = pre.next;
        }
        pre.next = new ListNode(val, pre.next);
        ++cnt;
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index >= cnt) {
            return;
        }
        var pre = dummy;
        while (index-- > 0) {
            pre = pre.next;
        }
        var t = pre.next;
        pre.next = t.next;
        t.next = null;
        --cnt;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MyLinkedList\", \"addAtHead\", \"addAtTail\", \"addAtIndex\", \"get\", \"deleteAtIndex\", \"get\"] [[], [1], [3], [1, 2], [1], [1], [1]]");
        try {
            MyLinkedList0707 _o = new MyLinkedList0707();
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
 * Your MyLinkedList0707 object will be instantiated and called as such:
 * MyLinkedList0707 obj = new MyLinkedList0707();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */