import util.*;

class DinnerPlates1172 {
    private int capacity;
    private List<Deque<Integer>> stacks = new ArrayList<>();
    private TreeSet<Integer> notFull = new TreeSet<>();

    public DinnerPlates1172(int capacity) {
        this.capacity = capacity;
    }

    public void push(int val) {
        if (notFull.isEmpty()) {
            stacks.add(new ArrayDeque<>());
            stacks.get(stacks.size() - 1).push(val);
            if (capacity > 1) {
                notFull.add(stacks.size() - 1);
            }
        } else {
            int index = notFull.first();
            stacks.get(index).push(val);
            if (stacks.get(index).size() == capacity) {
                notFull.pollFirst();
            }
        }
    }

    public int pop() {
        return popAtStack(stacks.size() - 1);
    }

    public int popAtStack(int index) {
        if (index < 0 || index >= stacks.size() || stacks.get(index).isEmpty()) {
            return -1;
        }
        int val = stacks.get(index).pop();
        if (index == stacks.size() - 1 && stacks.get(stacks.size() - 1).isEmpty()) {
            while (!stacks.isEmpty() && stacks.get(stacks.size() - 1).isEmpty()) {
                notFull.remove(stacks.size() - 1);
                stacks.remove(stacks.size() - 1);
            }
        } else {
            notFull.add(index);
        }
        return val;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"DinnerPlates\", \"push\", \"push\", \"push\", \"push\", \"push\", \"popAtStack\", \"push\", \"push\", \"popAtStack\", \"popAtStack\", \"pop\", \"pop\", \"pop\", \"pop\", \"pop\"] [[2], [1], [2], [3], [4], [5], [0], [20], [21], [0], [2], [], [], [], [], []]");
        try {
            DinnerPlates1172 _o = new DinnerPlates1172(2);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.push(1);
            _r.add("null");
            _o.push(2);
            _r.add("null");
            _o.push(3);
            _r.add("null");
            _o.push(4);
            _r.add("null");
            _o.push(5);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.popAtStack(0)));
            _o.push(20);
            _r.add("null");
            _o.push(21);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.popAtStack(0)));
            _r.add(LeetCodeUtils.show(_o.popAtStack(2)));
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            _r.add(LeetCodeUtils.show(_o.pop()));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, null, null, null, 2, null, null, 20, 21, 5, 4, 3, 1, -1]");
        System.out.println();
    }
}

/**
 * Your DinnerPlates1172 object will be instantiated and called as such:
 * DinnerPlates1172 obj = new DinnerPlates1172(capacity);
 * obj.push(val);
 * int param_2 = obj.pop();
 * int param_3 = obj.popAtStack(index);
 */