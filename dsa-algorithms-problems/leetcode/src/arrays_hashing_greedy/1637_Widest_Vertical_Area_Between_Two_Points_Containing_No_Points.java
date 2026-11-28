package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1637_Widest_Vertical_Area_Between_Two_Points_Containing_No_Points {
    public int maxWidthOfVerticalArea(int[][] points) {
        Arrays.sort(points, (a, b) -> a[0] - b[0]);
        int ans = 0;
        for (int i = 0; i < points.length - 1; ++i) {
            ans = Math.max(ans, points[i + 1][0] - points[i][0]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1637_Widest_Vertical_Area_Between_Two_Points_Containing_No_Points _tcSol = new Solution1637_Widest_Vertical_Area_Between_Two_Points_Containing_No_Points();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "points = [[8,7],[9,9],[7,4],[9,7]]");
        try {
            int[][] points = new int[][]{new int[]{8, 7}, new int[]{9, 9}, new int[]{7, 4}, new int[]{9, 7}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxWidthOfVerticalArea(points)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "points = [[3,1],[9,0],[1,0],[1,4],[5,3],[8,8]]");
        try {
            int[][] points = new int[][]{new int[]{3, 1}, new int[]{9, 0}, new int[]{1, 0}, new int[]{1, 4}, new int[]{5, 3}, new int[]{8, 8}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxWidthOfVerticalArea(points)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}