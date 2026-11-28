package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2149_Rearrange_Array_Elements_by_Sign {
    public int[] rearrangeArray(int[] nums) {
        int[] ans = new int[nums.length];
        int i = 0, j = 1;
        for (int x : nums) {
            if (x > 0) {
                ans[i] = x;
                i += 2;
            } else {
                ans[j] = x;
                j += 2;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2149_Rearrange_Array_Elements_by_Sign _tcSol = new Solution2149_Rearrange_Array_Elements_by_Sign();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,1,-2,-5,2,-4]");
        try {
            int[] nums = new int[]{3, 1, -2, -5, 2, -4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rearrangeArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,-2,1,-5,2,-4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [-1,1]");
        try {
            int[] nums = new int[]{-1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rearrangeArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,-1]");
        System.out.println();
    }
}