package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1266_Minimum_Time_Visiting_All_Points {
    public int minTimeToVisitAllPoints(int[][] points) {
        int ans = 0;
        for (int i = 1; i < points.length; ++i) {
            int dx = Math.abs(points[i][0] - points[i - 1][0]);
            int dy = Math.abs(points[i][1] - points[i - 1][1]);
            ans += Math.max(dx, dy);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1266_Minimum_Time_Visiting_All_Points _tcSol = new Solution1266_Minimum_Time_Visiting_All_Points();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "points = [[1,1],[3,4],[-1,0]]");
        try {
            int[][] points = new int[][]{new int[]{1, 1}, new int[]{3, 4}, new int[]{-1, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minTimeToVisitAllPoints(points)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "points = [[3,2],[-2,2]]");
        try {
            int[][] points = new int[][]{new int[]{3, 2}, new int[]{-2, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minTimeToVisitAllPoints(points)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}