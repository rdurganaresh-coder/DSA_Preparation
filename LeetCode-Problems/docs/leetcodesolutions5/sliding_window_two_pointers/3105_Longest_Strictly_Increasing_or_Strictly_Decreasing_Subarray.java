import util.*;

class Solution3105_Longest_Strictly_Increasing_or_Strictly_Decreasing_Subarray {
    public int longestMonotonicSubarray(int[] nums) {
        int ans = 1;
        for (int i = 1, t = 1; i < nums.length; ++i) {
            if (nums[i - 1] < nums[i]) {
                ans = Math.max(ans, ++t);
            } else {
                t = 1;
            }
        }
        for (int i = 1, t = 1; i < nums.length; ++i) {
            if (nums[i - 1] > nums[i]) {
                ans = Math.max(ans, ++t);
            } else {
                t = 1;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3105_Longest_Strictly_Increasing_or_Strictly_Decreasing_Subarray _tcSol = new Solution3105_Longest_Strictly_Increasing_or_Strictly_Decreasing_Subarray();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,4,3,3,2]");
        try {
            int[] nums = new int[]{1, 4, 3, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestMonotonicSubarray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,3,3,3]");
        try {
            int[] nums = new int[]{3, 3, 3, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestMonotonicSubarray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [3,2,1]");
        try {
            int[] nums = new int[]{3, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestMonotonicSubarray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}