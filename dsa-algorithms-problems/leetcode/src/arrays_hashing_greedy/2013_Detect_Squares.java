package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.HashMap;
import java.util.Map;

class DetectSquares2013 {
    private Map<Integer, Map<Integer, Integer>> cnt = new HashMap<>();

    public DetectSquares2013() {
    }

    public void add(int[] point) {
        int x = point[0], y = point[1];
        cnt.computeIfAbsent(x, k -> new HashMap<>()).merge(y, 1, Integer::sum);
    }

    public int count(int[] point) {
        int x1 = point[0], y1 = point[1];
        if (!cnt.containsKey(x1)) {
            return 0;
        }
        int ans = 0;
        for (var e : cnt.entrySet()) {
            int x2 = e.getKey();
            if (x2 != x1) {
                int d = x2 - x1;
                var cnt1 = cnt.get(x1);
                var cnt2 = e.getValue();
                ans += cnt2.getOrDefault(y1, 0) * cnt1.getOrDefault(y1 + d, 0)
                    * cnt2.getOrDefault(y1 + d, 0);
                ans += cnt2.getOrDefault(y1, 0) * cnt1.getOrDefault(y1 - d, 0)
                    * cnt2.getOrDefault(y1 - d, 0);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"DetectSquares\", \"add\", \"add\", \"add\", \"count\", \"count\", \"add\", \"count\"] [[], [[3, 10]], [[11, 2]], [[3, 2]], [[11, 10]], [[14, 8]], [[11, 2]], [[11, 10]]]");
        try {
            DetectSquares2013 _o = new DetectSquares2013();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _o.add(new int[]{3, 10});
            _r.add("null");
            _o.add(new int[]{11, 2});
            _r.add("null");
            _o.add(new int[]{3, 2});
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.count(new int[]{11, 10})));
            _r.add(LeetCodeUtils.show(_o.count(new int[]{14, 8})));
            _o.add(new int[]{11, 2});
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.count(new int[]{11, 10})));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, null, null, null, 1, 0, null, 2]");
        System.out.println();
    }
}

/**
 * Your DetectSquares2013 object will be instantiated and called as such:
 * DetectSquares2013 obj = new DetectSquares2013();
 * obj.add(point);
 * int param_2 = obj.count(point);
 */