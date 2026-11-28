package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class RecentCounter0933_2 {
    private int[] s = new int[10010];
    private int idx;

    public RecentCounter0933_2() {
    }

    public int ping(int t) {
        s[idx++] = t;
        return idx - search(t - 3000);
    }

    private int search(int x) {
        int left = 0, right = idx;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (s[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"RecentCounter\", \"ping\", \"ping\", \"ping\", \"ping\"] [[], [1], [100], [3001], [3002]]");
        try {
            RecentCounter0933_2 _o = new RecentCounter0933_2();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.ping(1)));
            _r.add(LeetCodeUtils.show(_o.ping(100)));
            _r.add(LeetCodeUtils.show(_o.ping(3001)));
            _r.add(LeetCodeUtils.show(_o.ping(3002)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 1, 2, 3, 3]");
        System.out.println();
    }
}

/**
 * Your RecentCounter0933_2 object will be instantiated and called as such:
 * RecentCounter0933_2 obj = new RecentCounter0933_2();
 * int param_1 = obj.ping(t);
 */
