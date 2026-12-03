import util.*;

class FreqStack0895_2 {
    private Map<Integer, Integer> cnt = new HashMap<>();
    private Map<Integer, Deque<Integer>> d = new HashMap<>();
    private int mx;

    public FreqStack0895_2() {
    }

    public void push(int val) {
        cnt.put(val, cnt.getOrDefault(val, 0) + 1);
        int t = cnt.get(val);
        d.computeIfAbsent(t, k -> new ArrayDeque<>()).push(val);
        mx = Math.max(mx, t);
    }

    public int pop() {
        int val = d.get(mx).pop();
        cnt.put(val, cnt.get(val) - 1);
        if (d.get(mx).isEmpty()) {
            --mx;
        }
        return val;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"FreqStack\", \"push\", \"push\", \"push\", \"push\", \"push\", \"push\", \"pop\", \"pop\", \"pop\", \"pop\"] [[], [5], [7], [5], [7], [4], [5], [], [], [], []]");
        try {
            FreqStack0895_2 _o = new FreqStack0895_2();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.push(5);
            _r.add("null");
            _o.push(7);
            _r.add("null");
            _o.push(5);
            _r.add("null");
            _o.push(7);
            _r.add("null");
            _o.push(4);
            _r.add("null");
            _o.push(5);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, null, null, null, null, 5, 7, 5, 4]");
        System.out.println();
    }
}

/**
 * Your FreqStack0895_2 object will be instantiated and called as such:
 * FreqStack0895_2 obj = new FreqStack0895_2();
 * obj.push(val);
 * int param_2 = obj.pop();
 */