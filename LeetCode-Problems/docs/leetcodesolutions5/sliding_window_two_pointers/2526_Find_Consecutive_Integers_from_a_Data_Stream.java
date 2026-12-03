import util.*;

class DataStream2526 {
    private int cnt;
    private int val;
    private int k;

    public DataStream2526(int value, int k) {
        val = value;
        this.k = k;
    }

    public boolean consec(int num) {
        cnt = num == val ? cnt + 1 : 0;
        return cnt >= k;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"DataStream\", \"consec\", \"consec\", \"consec\", \"consec\"] [[4, 3], [4], [4], [4], [3]]");
        try {
            DataStream2526 _o = new DataStream2526(4, 3);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.consec(4)));
            _r.add(LeetCodeUtils.show(_o.consec(4)));
            _r.add(LeetCodeUtils.show(_o.consec(4)));
            _r.add(LeetCodeUtils.show(_o.consec(3)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, false, false, true, false]");
        System.out.println();
    }
}

/**
 * Your DataStream2526 object will be instantiated and called as such:
 * DataStream2526 obj = new DataStream2526(value, k);
 * boolean param_1 = obj.consec(num);
 */