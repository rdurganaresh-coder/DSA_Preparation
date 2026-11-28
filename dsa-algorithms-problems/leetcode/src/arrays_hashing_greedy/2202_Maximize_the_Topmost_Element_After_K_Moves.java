package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2202_Maximize_the_Topmost_Element_After_K_Moves {
    public int maximumTop(int[] nums, int k) {
        if (k == 0) {
            return nums[0];
        }
        int n = nums.length;
        if (n == 1) {
            if (k % 2 == 1) {
                return -1;
            }
            return nums[0];
        }
        int ans = -1;
        for (int i = 0; i < Math.min(k - 1, n); ++i) {
            ans = Math.max(ans, nums[i]);
        }
        if (k < n) {
            ans = Math.max(ans, nums[k]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2202_Maximize_the_Topmost_Element_After_K_Moves _tcSol = new Solution2202_Maximize_the_Topmost_Element_After_K_Moves();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,2,2,4,0,6], k = 4");
        try {
            int[] nums = new int[]{5, 2, 2, 4, 0, 6};
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumTop(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2], k = 1");
        try {
            int[] nums = new int[]{2};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumTop(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}