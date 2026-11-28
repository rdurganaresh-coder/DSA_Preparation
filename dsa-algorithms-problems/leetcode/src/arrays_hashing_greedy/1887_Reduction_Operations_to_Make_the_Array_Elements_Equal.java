package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1887_Reduction_Operations_to_Make_the_Array_Elements_Equal {
    public int reductionOperations(int[] nums) {
        Arrays.sort(nums);
        int ans = 0, cnt = 0;
        for (int i = 1; i < nums.length; ++i) {
            if (nums[i] != nums[i - 1]) {
                ++cnt;
            }
            ans += cnt;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1887_Reduction_Operations_to_Make_the_Array_Elements_Equal _tcSol = new Solution1887_Reduction_Operations_to_Make_the_Array_Elements_Equal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,1,3]");
        try {
            int[] nums = new int[]{5, 1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reductionOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1,1]");
        try {
            int[] nums = new int[]{1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reductionOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,1,2,2,3]");
        try {
            int[] nums = new int[]{1, 1, 2, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reductionOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}