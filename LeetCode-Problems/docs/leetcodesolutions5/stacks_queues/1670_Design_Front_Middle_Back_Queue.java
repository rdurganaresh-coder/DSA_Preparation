import util.*;

class FrontMiddleBackQueue1670 {
    private Deque<Integer> q1 = new ArrayDeque<>();
    private Deque<Integer> q2 = new ArrayDeque<>();

    public FrontMiddleBackQueue1670() {
    }

    public void pushFront(int val) {
        q1.offerFirst(val);
        rebalance();
    }

    public void pushMiddle(int val) {
        q1.offerLast(val);
        rebalance();
    }

    public void pushBack(int val) {
        q2.offerLast(val);
        rebalance();
    }

    public int popFront() {
        if (q1.isEmpty() && q2.isEmpty()) {
            return -1;
        }
        int val = q1.isEmpty() ? q2.pollFirst() : q1.pollFirst();
        rebalance();
        return val;
    }

    public int popMiddle() {
        if (q1.isEmpty() && q2.isEmpty()) {
            return -1;
        }
        int val = q1.size() == q2.size() ? q1.pollLast() : q2.pollFirst();
        rebalance();
        return val;
    }

    public int popBack() {
        if (q2.isEmpty()) {
            return -1;
        }
        int val = q2.pollLast();
        rebalance();
        return val;
    }

    private void rebalance() {
        if (q1.size() > q2.size()) {
            q2.offerFirst(q1.pollLast());
        }
        if (q2.size() > q1.size() + 1) {
            q1.offerLast(q2.pollFirst());
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"FrontMiddleBackQueue\", \"pushFront\", \"pushBack\", \"pushMiddle\", \"pushMiddle\", \"popFront\", \"popMiddle\", \"popMiddle\", \"popBack\", \"popFront\"] [[], [1], [2], [3], [4], [], [], [], [], []]");
        try {
            FrontMiddleBackQueue1670 _o = new FrontMiddleBackQueue1670();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.pushFront(1);
            _r.add("null");
            _o.pushBack(2);
            _r.add("null");
            _o.pushMiddle(3);
            _r.add("null");
            _o.pushMiddle(4);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.popFront()));
            _r.add(LeetCodeUtils.show(_o.popMiddle()));
            _r.add(LeetCodeUtils.show(_o.popMiddle()));
            _r.add(LeetCodeUtils.show(_o.popBack()));
            _r.add(LeetCodeUtils.show(_o.popFront()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, null, null, 1, 3, 4, 2, -1]");
        System.out.println();
    }
}

/**
 * Your FrontMiddleBackQueue1670 object will be instantiated and called as such:
 * FrontMiddleBackQueue1670 obj = new FrontMiddleBackQueue1670();
 * obj.pushFront(val);
 * obj.pushMiddle(val);
 * obj.pushBack(val);
 * int param_4 = obj.popFront();
 * int param_5 = obj.popMiddle();
 * int param_6 = obj.popBack();
 */