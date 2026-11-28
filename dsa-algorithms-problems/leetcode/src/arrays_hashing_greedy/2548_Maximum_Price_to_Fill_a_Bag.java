package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2548_Maximum_Price_to_Fill_a_Bag {
    public double maxPrice(int[][] items, int capacity) {
        Arrays.sort(items, (a, b) -> a[1] * b[0] - a[0] * b[1]);
        double ans = 0;
        for (var e : items) {
            int p = e[0], w = e[1];
            int v = Math.min(w, capacity);
            ans += v * 1.0 / w * p;
            capacity -= v;
        }
        return capacity > 0 ? -1 : ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2548_Maximum_Price_to_Fill_a_Bag _tcSol = new Solution2548_Maximum_Price_to_Fill_a_Bag();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "items = [[50,1],[10,8]], capacity = 5");
        try {
            int[][] items = new int[][]{new int[]{50, 1}, new int[]{10, 8}};
            int capacity = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxPrice(items, capacity)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "55.00000");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "items = [[100,30]], capacity = 50");
        try {
            int[][] items = new int[][]{new int[]{100, 30}};
            int capacity = 50;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxPrice(items, capacity)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1.00000");
        System.out.println();
    }
}