package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2357_Make_Array_Zero_by_Subtracting_Equal_Amounts {
    public int minimumOperations(int[] nums) {
        boolean[] s = new boolean[101];
        s[0] = true;
        int ans = 0;
        for (int x : nums) {
            if (!s[x]) {
                ++ans;
                s[x] = true;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2357_Make_Array_Zero_by_Subtracting_Equal_Amounts _tcSol = new Solution2357_Make_Array_Zero_by_Subtracting_Equal_Amounts();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,5,0,3,5]");
        try {
            int[] nums = new int[]{1, 5, 0, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0]");
        try {
            int[] nums = new int[]{0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}