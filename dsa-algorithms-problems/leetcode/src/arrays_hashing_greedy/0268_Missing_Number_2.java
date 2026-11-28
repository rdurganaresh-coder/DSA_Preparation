package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

class Solution0268_Missing_Number_2 {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int ans = n;
        for (int i = 0; i < n; ++i) {
            ans += i - nums[i];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0268_Missing_Number_2 _tcSol = new Solution0268_Missing_Number_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,0,1]");
        try {
            int[] nums = new int[]{3, 0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.missingNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0,1]");
        try {
            int[] nums = new int[]{0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.missingNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [9,6,4,2,3,5,7,0,1]");
        try {
            int[] nums = new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.missingNumber(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();
    }
}