import util.*;

class MyStack0225 {
    private Deque<Integer> q1 = new ArrayDeque<>();
    private Deque<Integer> q2 = new ArrayDeque<>();

    public MyStack0225() {
    }

    public void push(int x) {
        q2.offer(x);
        while (!q1.isEmpty()) {
            q2.offer(q1.poll());
        }
        Deque<Integer> q = q1;
        q1 = q2;
        q2 = q;
    }

    public int pop() {
        return q1.poll();
    }

    public int top() {
        return q1.peek();
    }

    public boolean empty() {
        return q1.isEmpty();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"MyStack\", \"push\", \"push\", \"top\", \"pop\", \"empty\"] [[], [1], [2], [], [], []]");
        try {
            MyStack0225 _o = new MyStack0225();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.push(1);
            _r.add("null");
            _o.push(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.top()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.empty()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, 2, 2, false]");
        System.out.println();
    }
}

/**
 * Your MyStack0225 object will be instantiated and called as such:
 * MyStack0225 obj = new MyStack0225();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
