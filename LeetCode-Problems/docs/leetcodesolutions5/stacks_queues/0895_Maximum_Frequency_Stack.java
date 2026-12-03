import util.*;

class FreqStack0895 {
    private Map<Integer, Integer> cnt = new HashMap<>();
    private PriorityQueue<int[]> q
        = new PriorityQueue<>((a, b) -> a[0] == b[0] ? b[1] - a[1] : b[0] - a[0]);
    private int ts;

    public FreqStack0895() {
    }

    public void push(int val) {
        cnt.put(val, cnt.getOrDefault(val, 0) + 1);
        q.offer(new int[] {cnt.get(val), ++ts, val});
    }

    public int pop() {
        int val = q.poll()[2];
        cnt.put(val, cnt.get(val) - 1);
        return val;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"FreqStack\", \"push\", \"push\", \"push\", \"push\", \"push\", \"push\", \"pop\", \"pop\", \"pop\", \"pop\"] [[], [5], [7], [5], [7], [4], [5], [], [], [], []]");
        try {
            FreqStack0895 _o = new FreqStack0895();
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
 * Your FreqStack0895 object will be instantiated and called as such:
 * FreqStack0895 obj = new FreqStack0895();
 * obj.push(val);
 * int param_2 = obj.pop();
 */