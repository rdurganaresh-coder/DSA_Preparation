import util.*;

class Allocator2502 {
    private int[] m;

    public Allocator2502(int n) {
        m = new int[n];
    }

    public int allocate(int size, int mID) {
        int cnt = 0;
        for (int i = 0; i < m.length; ++i) {
            if (m[i] > 0) {
                cnt = 0;
            } else if (++cnt == size) {
                Arrays.fill(m, i - size + 1, i + 1, mID);
                return i - size + 1;
            }
        }
        return -1;
    }

    public int freeMemory(int mID) {
        int ans = 0;
        for (int i = 0; i < m.length; ++i) {
            if (m[i] == mID) {
                m[i] = 0;
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Allocator\", \"allocate\", \"allocate\", \"allocate\", \"freeMemory\", \"allocate\", \"allocate\", \"allocate\", \"freeMemory\", \"allocate\", \"freeMemory\"] [[10], [1, 1], [1, 2], [1, 3], [2], [3, 4], [1, 1], [1, 1], [1], [10, 2], [7]]");
        try {
            Allocator2502 _o = new Allocator2502(10);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.allocate(1, 1)));
            _r.add(LeetCodeUtils.show(_o.allocate(1, 2)));
            _r.add(LeetCodeUtils.show(_o.allocate(1, 3)));
            _r.add(LeetCodeUtils.show(_o.freeMemory(2)));
            _r.add(LeetCodeUtils.show(_o.allocate(3, 4)));
            _r.add(LeetCodeUtils.show(_o.allocate(1, 1)));
            _r.add(LeetCodeUtils.show(_o.allocate(1, 1)));
            _r.add(LeetCodeUtils.show(_o.freeMemory(1)));
            _r.add(LeetCodeUtils.show(_o.allocate(10, 2)));
            _r.add(LeetCodeUtils.show(_o.freeMemory(7)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 0, 1, 2, 1, 3, 1, 6, 3, -1, 0]");
        System.out.println();
    }
}

/**
 * Your Allocator2502 object will be instantiated and called as such:
 * Allocator2502 obj = new Allocator2502(n);
 * int param_1 = obj.allocate(size,mID);
 * int param_2 = obj.freeMemory(mID);
 */
