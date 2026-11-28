package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class RangeFreqQuery2080 {
    private Map<Integer, List<Integer>> g = new HashMap<>();

    public RangeFreqQuery2080(int[] arr) {
        for (int i = 0; i < arr.length; ++i) {
            g.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }
    }

    public int query(int left, int right, int value) {
        if (!g.containsKey(value)) {
            return 0;
        }
        var idx = g.get(value);
        int l = Collections.binarySearch(idx, left);
        l = l < 0 ? -l - 1 : l;
        int r = Collections.binarySearch(idx, right + 1);
        r = r < 0 ? -r - 1 : r;
        return r - l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"RangeFreqQuery\", \"query\", \"query\"] [[[12, 33, 4, 56, 22, 2, 34, 33, 22, 12, 34, 56]], [1, 2, 4], [0, 11, 33]]");
        try {
            RangeFreqQuery2080 _o = new RangeFreqQuery2080(new int[]{12, 33, 4, 56, 22, 2, 34, 33, 22, 12, 34, 56});
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.query(1, 2, 4)));
            _r.add(LeetCodeUtils.show(_o.query(0, 11, 33)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 1, 2]");
        System.out.println();
    }
}

/**
 * Your RangeFreqQuery2080 object will be instantiated and called as such:
 * RangeFreqQuery2080 obj = new RangeFreqQuery2080(arr);
 * int param_1 = obj.query(left,right,value);
 */