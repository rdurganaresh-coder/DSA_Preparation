package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2848_Points_That_Intersect_With_Cars {
    public int numberOfPoints(List<List<Integer>> nums) {
        int[] d = new int[102];
        for (var e : nums) {
            int start = e.get(0), end = e.get(1);
            ++d[start];
            --d[end + 1];
        }
        int ans = 0, s = 0;
        for (int x : d) {
            s += x;
            if (s > 0) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2848_Points_That_Intersect_With_Cars _tcSol = new Solution2848_Points_That_Intersect_With_Cars();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [[3,6],[1,5],[4,7]]");
        try {
            List<List<Integer>> nums = LeetCodeUtils.list(LeetCodeUtils.list(3, 6), LeetCodeUtils.list(1, 5), LeetCodeUtils.list(4, 7));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfPoints(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [[1,3],[5,8]]");
        try {
            List<List<Integer>> nums = LeetCodeUtils.list(LeetCodeUtils.list(1, 3), LeetCodeUtils.list(5, 8));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfPoints(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}
