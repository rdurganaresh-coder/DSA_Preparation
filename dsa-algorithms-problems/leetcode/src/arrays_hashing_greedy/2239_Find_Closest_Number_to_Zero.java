package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2239_Find_Closest_Number_to_Zero {
    public int findClosestNumber(int[] nums) {
        int ans = 0, d = 1 << 30;
        for (int x : nums) {
            int y = Math.abs(x);
            if (y < d || (y == d && x > ans)) {
                ans = x;
                d = y;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2239_Find_Closest_Number_to_Zero _tcSol = new Solution2239_Find_Closest_Number_to_Zero();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [-4,-2,1,4,8]");
        try {
            int[] nums = new int[]{-4, -2, 1, 4, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findClosestNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,-1,1]");
        try {
            int[] nums = new int[]{2, -1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findClosestNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}