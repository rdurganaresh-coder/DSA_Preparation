package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1051_Height_Checker {
    public int heightChecker(int[] heights) {
        int[] expected = heights.clone();
        Arrays.sort(expected);
        int ans = 0;
        for (int i = 0; i < heights.length; ++i) {
            if (heights[i] != expected[i]) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1051_Height_Checker _tcSol = new Solution1051_Height_Checker();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "heights = [1,1,4,2,1,3]");
        try {
            int[] heights = new int[]{1, 1, 4, 2, 1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.heightChecker(heights)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "heights = [5,1,2,3,4]");
        try {
            int[] heights = new int[]{5, 1, 2, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.heightChecker(heights)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "heights = [1,2,3,4,5]");
        try {
            int[] heights = new int[]{1, 2, 3, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.heightChecker(heights)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}