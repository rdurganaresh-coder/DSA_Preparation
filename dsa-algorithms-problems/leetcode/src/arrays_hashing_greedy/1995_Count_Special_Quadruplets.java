package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1995_Count_Special_Quadruplets {
    public int countQuadruplets(int[] nums) {
        int ans = 0, n = nums.length;
        for (int a = 0; a < n - 3; ++a) {
            for (int b = a + 1; b < n - 2; ++b) {
                for (int c = b + 1; c < n - 1; ++c) {
                    for (int d = c + 1; d < n; ++d) {
                        if (nums[a] + nums[b] + nums[c] == nums[d]) {
                            ++ans;
                        }
                    }
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1995_Count_Special_Quadruplets _tcSol = new Solution1995_Count_Special_Quadruplets();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,6]");
        try {
            int[] nums = new int[]{1, 2, 3, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countQuadruplets(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,3,6,4,5]");
        try {
            int[] nums = new int[]{3, 3, 6, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countQuadruplets(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,1,1,3,5]");
        try {
            int[] nums = new int[]{1, 1, 1, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countQuadruplets(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}