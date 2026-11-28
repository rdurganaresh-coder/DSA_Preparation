package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3028_Ant_on_the_Boundary {
    public int returnToBoundaryCount(int[] nums) {
        int ans = 0, s = 0;
        for (int x : nums) {
            s += x;
            if (s == 0) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3028_Ant_on_the_Boundary _tcSol = new Solution3028_Ant_on_the_Boundary();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,3,-5]");
        try {
            int[] nums = new int[]{2, 3, -5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.returnToBoundaryCount(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,2,-3,-4]");
        try {
            int[] nums = new int[]{3, 2, -3, -4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.returnToBoundaryCount(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}