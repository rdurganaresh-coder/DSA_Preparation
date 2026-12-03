import util.*;

class MyQueue0232 {
    private Deque<Integer> stk1 = new ArrayDeque<>();
    private Deque<Integer> stk2 = new ArrayDeque<>();

    public MyQueue0232() {
    }

    public void push(int x) {
        stk1.push(x);
    }

    public int pop() {
        move();
        return stk2.pop();
    }

    public int peek() {
        move();
        return stk2.peek();
    }

    public boolean empty() {
        return stk1.isEmpty() && stk2.isEmpty();
    }

    private void move() {
        while (stk2.isEmpty()) {
            while (!stk1.isEmpty()) {
                stk2.push(stk1.pop());
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MyQueue\", \"push\", \"push\", \"peek\", \"pop\", \"empty\"] [[], [1], [2], [], [], []]");
        try {
            MyQueue0232 _o = new MyQueue0232();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.push(1);
            _r.add("null");
            _o.push(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.peek()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.empty()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, 1, 1, false]");
        System.out.println();
    }
}

/**
 * Your MyQueue0232 object will be instantiated and called as such:
 * MyQueue0232 obj = new MyQueue0232();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */