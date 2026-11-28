package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayDeque;
import java.util.Deque;

class StockSpanner0901 {
    private Deque<int[]> stk = new ArrayDeque<>();

    public StockSpanner0901() {
    }

    public int next(int price) {
        int cnt = 1;
        while (!stk.isEmpty() && stk.peek()[0] <= price) {
            cnt += stk.pop()[1];
        }
        stk.push(new int[] {price, cnt});
        return cnt;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        System.out.println("Test 1");
        System.out.println("  Input   : " + "[\"StockSpanner\", \"next\", \"next\", \"next\", \"next\", \"next\", \"next\", \"next\"] [[], [100], [80], [60], [70], [60], [75], [85]]");
        try {
            StockSpanner0901 _o = new StockSpanner0901();
            java.util.List<String> _r = new java.util.ArrayList<>();
            _r.add("null");
            _r.add(LeetCodeUtils.show(_o.next(100)));
            _r.add(LeetCodeUtils.show(_o.next(80)));
            _r.add(LeetCodeUtils.show(_o.next(60)));
            _r.add(LeetCodeUtils.show(_o.next(70)));
            _r.add(LeetCodeUtils.show(_o.next(60)));
            _r.add(LeetCodeUtils.show(_o.next(75)));
            _r.add(LeetCodeUtils.show(_o.next(85)));
            System.out.println("  Output  : " + _r);
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[null, 1, 1, 1, 2, 1, 4, 6]");
        System.out.println();
    }
}

/**
 * Your StockSpanner0901 object will be instantiated and called as such:
 * StockSpanner0901 obj = new StockSpanner0901();
 * int param_1 = obj.next(price);
 */