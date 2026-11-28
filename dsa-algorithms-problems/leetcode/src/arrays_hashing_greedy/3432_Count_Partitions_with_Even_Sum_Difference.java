package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3432_Count_Partitions_with_Even_Sum_Difference {
    public int countPartitions(int[] nums) {
        int l = 0, r = 0;
        for (int x : nums) {
            r += x;
        }
        int ans = 0;
        for (int i = 0; i < nums.length - 1; ++i) {
            l += nums[i];
            r -= nums[i];
            if ((l - r) % 2 == 0) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3432_Count_Partitions_with_Even_Sum_Difference _tcSol = new Solution3432_Count_Partitions_with_Even_Sum_Difference();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [10,10,3,7,6]");
        try {
            int[] nums = new int[]{10, 10, 3, 7, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPartitions(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,2]");
        try {
            int[] nums = new int[]{1, 2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPartitions(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [2,4,6,8]");
        try {
            int[] nums = new int[]{2, 4, 6, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPartitions(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
