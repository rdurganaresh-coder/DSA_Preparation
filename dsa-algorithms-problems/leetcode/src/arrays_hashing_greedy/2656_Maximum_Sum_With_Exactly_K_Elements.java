package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2656_Maximum_Sum_With_Exactly_K_Elements {
    public int maximizeSum(int[] nums, int k) {
        int x = 0;
        for (int v : nums) {
            x = Math.max(x, v);
        }
        return k * x + k * (k - 1) / 2;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2656_Maximum_Sum_With_Exactly_K_Elements _tcSol = new Solution2656_Maximum_Sum_With_Exactly_K_Elements();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,4,5], k = 3");
        try {
            int[] nums = new int[]{1, 2, 3, 4, 5};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximizeSum(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "18");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5,5,5], k = 2");
        try {
            int[] nums = new int[]{5, 5, 5};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximizeSum(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "11");
        System.out.println();
    }
}