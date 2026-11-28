package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1014_Best_Sightseeing_Pair {
    public int maxScoreSightseeingPair(int[] values) {
        int ans = 0, mx = 0;
        for (int j = 0; j < values.length; ++j) {
            ans = Math.max(ans, mx + values[j] - j);
            mx = Math.max(mx, values[j] + j);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1014_Best_Sightseeing_Pair _tcSol = new Solution1014_Best_Sightseeing_Pair();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "values = [8,1,5,2,6]");
        try {
            int[] values = new int[]{8, 1, 5, 2, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScoreSightseeingPair(values)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "11");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "values = [1,2]");
        try {
            int[] values = new int[]{1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScoreSightseeingPair(values)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}
