package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0452_Minimum_Number_of_Arrows_to_Burst_Balloons {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, Comparator.comparingInt(a -> a[1]));
        int ans = 0;
        long last = -(1L << 60);
        for (var p : points) {
            int a = p[0], b = p[1];
            if (a > last) {
                ++ans;
                last = b;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0452_Minimum_Number_of_Arrows_to_Burst_Balloons _tcSol = new Solution0452_Minimum_Number_of_Arrows_to_Burst_Balloons();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "points = [[10,16],[2,8],[1,6],[7,12]]");
        try {
            int[][] points = new int[][]{new int[]{10, 16}, new int[]{2, 8}, new int[]{1, 6}, new int[]{7, 12}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinArrowShots(points)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "points = [[1,2],[3,4],[5,6],[7,8]]");
        try {
            int[][] points = new int[][]{new int[]{1, 2}, new int[]{3, 4}, new int[]{5, 6}, new int[]{7, 8}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinArrowShots(points)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "points = [[1,2],[2,3],[3,4],[4,5]]");
        try {
            int[][] points = new int[][]{new int[]{1, 2}, new int[]{2, 3}, new int[]{3, 4}, new int[]{4, 5}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinArrowShots(points)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}