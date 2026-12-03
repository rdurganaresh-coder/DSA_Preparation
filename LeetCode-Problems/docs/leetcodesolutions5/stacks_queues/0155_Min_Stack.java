import util.*;

class MinStack0155 {
    private Deque<Integer> stk1 = new ArrayDeque<>();
    private Deque<Integer> stk2 = new ArrayDeque<>();

    public MinStack0155() {
        stk2.push(Integer.MAX_VALUE);
    }

    public void push(int val) {
        stk1.push(val);
        stk2.push(Math.min(val, stk2.peek()));
    }

    public void pop() {
        stk1.pop();
        stk2.pop();
    }

    public int top() {
        return stk1.peek();
    }

    public int getMin() {
        return stk2.peek();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MinStack\",\"push\",\"push\",\"push\",\"getMin\",\"pop\",\"top\",\"getMin\"] [[],[-2],[0],[-3],[],[],[],[]]");
        try {
            MinStack0155 _o = new MinStack0155();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.push(-2);
            _r.add("null");
            _o.push(0);
            _r.add("null");
            _o.push(-3);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.getMin()));
            _o.pop();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.top()));
            _r.add(LeetCodeUtils.show(_o.getMin()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null,null,null,null,-3,null,0,-2]");
        System.out.println();
    }
}

/**
 * Your MinStack0155 object will be instantiated and called as such:
 * MinStack0155 obj = new MinStack0155();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */