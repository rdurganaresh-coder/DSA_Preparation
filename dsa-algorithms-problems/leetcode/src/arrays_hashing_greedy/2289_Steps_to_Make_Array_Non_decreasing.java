package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2289_Steps_to_Make_Array_Non_decreasing {
    public int totalSteps(int[] nums) {
        Deque<Integer> stk = new ArrayDeque<>();
        int ans = 0;
        int n = nums.length;
        int[] dp = new int[n];
        for (int i = n - 1; i >= 0; --i) {
            while (!stk.isEmpty() && nums[i] > nums[stk.peek()]) {
                dp[i] = Math.max(dp[i] + 1, dp[stk.pop()]);
                ans = Math.max(ans, dp[i]);
            }
            stk.push(i);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2289_Steps_to_Make_Array_Non_decreasing _tcSol = new Solution2289_Steps_to_Make_Array_Non_decreasing();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,3,4,4,7,3,6,11,8,5,11]");
        try {
            int[] nums = new int[]{5, 3, 4, 4, 7, 3, 6, 11, 8, 5, 11};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.totalSteps(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,5,7,7,13]");
        try {
            int[] nums = new int[]{4, 5, 7, 7, 13};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.totalSteps(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}