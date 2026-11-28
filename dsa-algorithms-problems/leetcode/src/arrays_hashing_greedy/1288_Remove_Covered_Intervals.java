package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1288_Remove_Covered_Intervals {
    public int removeCoveredIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);
        int ans = 0, pre = Integer.MIN_VALUE;
        for (var e : intervals) {
            int cur = e[1];
            if (cur > pre) {
                ++ans;
                pre = cur;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1288_Remove_Covered_Intervals _tcSol = new Solution1288_Remove_Covered_Intervals();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "intervals = [[1,4],[3,6],[2,8]]");
        try {
            int[][] intervals = new int[][]{new int[]{1, 4}, new int[]{3, 6}, new int[]{2, 8}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeCoveredIntervals(intervals)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "intervals = [[1,4],[2,3]]");
        try {
            int[][] intervals = new int[][]{new int[]{1, 4}, new int[]{2, 3}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeCoveredIntervals(intervals)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
