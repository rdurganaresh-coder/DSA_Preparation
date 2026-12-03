import util.*;

class Allocator2502_2 {
    private TreeMap<Integer, Integer> tm = new TreeMap<>();
    private Map<Integer, List<Integer>> d = new HashMap<>();

    public Allocator2502_2(int n) {
        tm.put(-1, -1);
        tm.put(n, n);
    }

    public int allocate(int size, int mID) {
        int s = -1;
        for (var entry : tm.entrySet()) {
            int v = entry.getKey();
            if (s != -1) {
                int e = v - 1;
                if (e - s + 1 >= size) {
                    tm.put(s, s + size - 1);
                    d.computeIfAbsent(mID, k -> new ArrayList<>()).add(s);
                    return s;
                }
            }
            s = entry.getValue() + 1;
        }
        return -1;
    }

    public int freeMemory(int mID) {
        int ans = 0;
        for (int s : d.getOrDefault(mID, List.of())) {
            int e = tm.remove(s);
            ans += e - s + 1;
        }
        d.remove(mID);
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"Allocator\", \"allocate\", \"allocate\", \"allocate\", \"freeMemory\", \"allocate\", \"allocate\", \"allocate\", \"freeMemory\", \"allocate\", \"freeMemory\"] [[10], [1, 1], [1, 2], [1, 3], [2], [3, 4], [1, 1], [1, 1], [1], [10, 2], [7]]");
        try {
            Allocator2502_2 _o = new Allocator2502_2(10);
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
 * Your Allocator2502_2 object will be instantiated and called as such:
 * Allocator2502_2 obj = new Allocator2502_2(n);
 * int param_1 = obj.allocate(size,mID);
 * int param_2 = obj.freeMemory(mID);
 */
