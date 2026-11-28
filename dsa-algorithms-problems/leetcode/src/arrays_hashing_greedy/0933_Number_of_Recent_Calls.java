package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayDeque;
import java.util.Deque;

class RecentCounter0933 {
    private Deque<Integer> q = new ArrayDeque<>();

    public RecentCounter0933() {
    }

    public int ping(int t) {
        q.offer(t);
        while (q.peek() < t - 3000) {
            q.poll();
        }
        return q.size();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"RecentCounter\", \"ping\", \"ping\", \"ping\", \"ping\"] [[], [1], [100], [3001], [3002]]");
        try {
            RecentCounter0933 _o = new RecentCounter0933();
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
 * Your RecentCounter0933 object will be instantiated and called as such:
 * RecentCounter0933 obj = new RecentCounter0933();
 * int param_1 = obj.ping(t);
 */
