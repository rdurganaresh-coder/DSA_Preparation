package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2216_Minimum_Deletions_to_Make_Array_Beautiful {
    public int minDeletion(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 0; i < n - 1; ++i) {
            if (nums[i] == nums[i + 1]) {
                ++ans;
            } else {
                ++i;
            }
        }
        ans += (n - ans) % 2;
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2216_Minimum_Deletions_to_Make_Array_Beautiful _tcSol = new Solution2216_Minimum_Deletions_to_Make_Array_Beautiful();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,1,2,3,5]");
        try {
            int[] nums = new int[]{1, 1, 2, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDeletion(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1,2,2,3,3]");
        try {
            int[] nums = new int[]{1, 1, 2, 2, 3, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDeletion(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}