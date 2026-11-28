package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class SeatManager1845 {
    private PriorityQueue<Integer> q = new PriorityQueue<>();

    public SeatManager1845(int n) {
        for (int i = 1; i <= n; ++i) {
            q.offer(i);
        }
    }

    public int reserve() {
        return q.poll();
    }

    public void unreserve(int seatNumber) {
        q.offer(seatNumber);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"SeatManager\", \"reserve\", \"reserve\", \"unreserve\", \"reserve\", \"reserve\", \"reserve\", \"reserve\", \"unreserve\"] [[5], [], [], [2], [], [], [], [], [5]]");
        try {
            SeatManager1845 _o = new SeatManager1845(5);
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.reserve()));
            _r.add(LeetCodeUtils.show(_o.reserve()));
            _o.unreserve(2);
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.reserve()));
            _r.add(LeetCodeUtils.show(_o.reserve()));
            _r.add(LeetCodeUtils.show(_o.reserve()));
            _r.add(LeetCodeUtils.show(_o.reserve()));
            _o.unreserve(5);
            _r.add("null");
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 1, 2, null, 2, 3, 4, 5, null]");
        System.out.println();
    }
}

/**
 * Your SeatManager1845 object will be instantiated and called as such:
 * SeatManager1845 obj = new SeatManager1845(n);
 * int param_1 = obj.reserve();
 * obj.unreserve(seatNumber);
 */