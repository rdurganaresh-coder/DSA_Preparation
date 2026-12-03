import util.*;

class LockingTree1993_2 {
    private int[] locked;
    private int[] parent;
    private List<Integer>[] children;

    public LockingTree1993_2(int[] parent) {
        int n = parent.length;
        locked = new int[n];
        this.parent = parent;
        children = new List[n];
        Arrays.fill(locked, -1);
        Arrays.setAll(children, i -> new ArrayList<>());
        for (int i = 1; i < n; i++) {
            children[parent[i]].add(i);
        }
    }

    public boolean lock(int num, int user) {
        if (locked[num] == -1) {
            locked[num] = user;
            return true;
        }
        return false;
    }

    public boolean unlock(int num, int user) {
        if (locked[num] == user) {
            locked[num] = -1;
            return true;
        }
        return false;
    }

    public boolean upgrade(int num, int user) {
        int x = num;
        while (x != -1) {
            if (locked[x] != -1) {
                return false;
            }
            x = parent[x];
        }
        boolean find = false;
        Deque<Integer> stk = new ArrayDeque<>();
        stk.addAll(children[num]);
        while (!stk.isEmpty()) {
            int cur = stk.pop();
            if (locked[cur] != -1) {
                locked[cur] = -1;
                find = true;
            }
            for (int y : children[cur]) {
                stk.push(y);
            }
        }
        if (!find) {
            return false;
        }
        locked[num] = user;
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"LockingTree\", \"lock\", \"unlock\", \"unlock\", \"lock\", \"upgrade\", \"lock\"] [[[-1, 0, 0, 1, 1, 2, 2]], [2, 2], [2, 3], [2, 2], [4, 5], [0, 1], [0, 1]]");
        try {
            LockingTree1993_2 _o = new LockingTree1993_2(new int[]{-1, 0, 0, 1, 1, 2, 2});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.lock(2, 2)));
            _r.add(LeetCodeUtils.show(_o.unlock(2, 3)));
            _r.add(LeetCodeUtils.show(_o.unlock(2, 2)));
            _r.add(LeetCodeUtils.show(_o.lock(4, 5)));
            _r.add(LeetCodeUtils.show(_o.upgrade(0, 1)));
            _r.add(LeetCodeUtils.show(_o.lock(0, 1)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, true, false, true, true, true, false]");
        System.out.println();
    }
}

/**
 * Your LockingTree1993_2 object will be instantiated and called as such:
 * LockingTree1993_2 obj = new LockingTree1993_2(parent);
 * boolean param_1 = obj.lock(num,user);
 * boolean param_2 = obj.unlock(num,user);
 * boolean param_3 = obj.upgrade(num,user);
 */
