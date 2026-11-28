package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1094_Car_Pooling {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] d = new int[1001];
        for (var trip : trips) {
            int x = trip[0], f = trip[1], t = trip[2];
            d[f] += x;
            d[t] -= x;
        }
        int s = 0;
        for (int x : d) {
            s += x;
            if (s > capacity) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1094_Car_Pooling _tcSol = new Solution1094_Car_Pooling();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "trips = [[2,1,5],[3,3,7]], capacity = 4");
        try {
            int[][] trips = new int[][]{new int[]{2, 1, 5}, new int[]{3, 3, 7}};
            int capacity = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.carPooling(trips, capacity)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "trips = [[2,1,5],[3,3,7]], capacity = 5");
        try {
            int[][] trips = new int[][]{new int[]{2, 1, 5}, new int[]{3, 3, 7}};
            int capacity = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.carPooling(trips, capacity)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}