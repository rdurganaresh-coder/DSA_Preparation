import util.*;

class MovingAverage0346_2 {
    private Deque<Integer> q = new ArrayDeque<>();
    private int n;
    private int s;

    public MovingAverage0346_2(int size) {
        n = size;
    }

    public double next(int val) {
        if (q.size() == n) {
            s -= q.pollFirst();
        }
        q.offer(val);
        s += val;
        return s * 1.0 / q.size();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MovingAverage\", \"next\", \"next\", \"next\", \"next\"] [[3], [1], [10], [3], [5]]");
        try {
            MovingAverage0346_2 _o = new MovingAverage0346_2(3);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.next(1)));
            _r.add(LeetCodeUtils.show(_o.next(10)));
            _r.add(LeetCodeUtils.show(_o.next(3)));
            _r.add(LeetCodeUtils.show(_o.next(5)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 1.0, 5.5, 4.66667, 6.0]");
        System.out.println();
    }
}

/**
 * Your MovingAverage0346_2 object will be instantiated and called as such:
 * MovingAverage0346_2 obj = new MovingAverage0346_2(size);
 * double param_1 = obj.next(val);
 */