import util.*;

class Solution3364_Minimum_Positive_Sum_Subarray {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int n = nums.size();
        final int inf = Integer.MAX_VALUE;
        int ans = inf;
        for (int i = 0; i < n; ++i) {
            int s = 0;
            for (int j = i; j < n; ++j) {
                s += nums.get(j);
                int k = j - i + 1;
                if (k >= l && k <= r && s > 0) {
                    ans = Math.min(ans, s);
                }
            }
        }
        return ans == inf ? -1 : ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3364_Minimum_Positive_Sum_Subarray _tcSol = new Solution3364_Minimum_Positive_Sum_Subarray();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3, -2, 1, 4], l = 2, r = 3");
        try {
            List<Integer> nums = LeetCodeUtils.list(3, -2, 1, 4);
            int l = 2;
            int r = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSumSubarray(nums, l, r)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [-2, 2, -3, 1], l = 2, r = 3");
        try {
            List<Integer> nums = LeetCodeUtils.list(-2, 2, -3, 1);
            int l = 2;
            int r = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSumSubarray(nums, l, r)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1, 2, 3, 4], l = 2, r = 4");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 2, 3, 4);
            int l = 2;
            int r = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSumSubarray(nums, l, r)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
