import util.*;

class CustomStack1381 {
    private int[] stk;
    private int[] add;
    private int i;

    public CustomStack1381(int maxSize) {
        stk = new int[maxSize];
        add = new int[maxSize];
    }

    public void push(int x) {
        if (i < stk.length) {
            stk[i++] = x;
        }
    }

    public int pop() {
        if (i <= 0) {
            return -1;
        }
        int ans = stk[--i] + add[i];
        if (i > 0) {
            add[i - 1] += add[i];
        }
        add[i] = 0;
        return ans;
    }

    public void increment(int k, int val) {
        if (i > 0) {
            add[Math.min(i, k) - 1] += val;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"CustomStack\",\"push\",\"push\",\"pop\",\"push\",\"push\",\"push\",\"increment\",\"increment\",\"pop\",\"pop\",\"pop\",\"pop\"] [[3],[1],[2],[],[2],[3],[4],[5,100],[2,100],[],[],[],[]]");
        try {
            CustomStack1381 _o = new CustomStack1381(3);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.push(1);
            _r.add("null");
            _o.push(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.pop()));
            _o.push(2);
            _r.add("null");
            _o.push(3);
            _r.add("null");
            _o.push(4);
            _r.add("null");
            _o.increment(5, 100);
            _r.add("null");
            _o.increment(2, 100);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,null,null,2,null,null,null,null,null,103,202,201,-1]");
        System.out.println();
    }
}

/**
 * Your CustomStack1381 object will be instantiated and called as such:
 * CustomStack1381 obj = new CustomStack1381(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */