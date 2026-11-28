package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1578_Minimum_Time_to_Make_Rope_Colorful {
    public int minCost(String colors, int[] neededTime) {
        int ans = 0;
        int n = neededTime.length;
        for (int i = 0, j = 0; i < n; i = j) {
            j = i;
            int s = 0, mx = 0;
            while (j < n && colors.charAt(j) == colors.charAt(i)) {
                s += neededTime[j];
                mx = Math.max(mx, neededTime[j]);
                ++j;
            }
            if (j - i > 1) {
                ans += s - mx;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1578_Minimum_Time_to_Make_Rope_Colorful _tcSol = new Solution1578_Minimum_Time_to_Make_Rope_Colorful();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "colors = \"abaac\", neededTime = [1,2,3,4,5]");
        try {
            String colors = "abaac";
            int[] neededTime = new int[]{1, 2, 3, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minCost(colors, neededTime)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "colors = \"abc\", neededTime = [1,2,3]");
        try {
            String colors = "abc";
            int[] neededTime = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minCost(colors, neededTime)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "colors = \"aabaa\", neededTime = [1,2,3,4,1]");
        try {
            String colors = "aabaa";
            int[] neededTime = new int[]{1, 2, 3, 4, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minCost(colors, neededTime)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}