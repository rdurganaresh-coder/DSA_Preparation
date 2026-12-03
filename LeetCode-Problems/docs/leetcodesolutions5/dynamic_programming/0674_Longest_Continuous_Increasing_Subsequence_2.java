import util.*;

class Solution0674_Longest_Continuous_Increasing_Subsequence_2 {
    public int findLengthOfLCIS(int[] nums) {
        int ans = 1;
        int n = nums.length;
        for (int i = 0; i < n;) {
            int j = i + 1;
            while (j < n && nums[j - 1] < nums[j]) {
                ++j;
            }
            ans = Math.max(ans, j - i);
            i = j;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0674_Longest_Continuous_Increasing_Subsequence_2 _tcSol = new Solution0674_Longest_Continuous_Increasing_Subsequence_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,3,5,4,7]");
        try {
            int[] nums = new int[]{1, 3, 5, 4, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findLengthOfLCIS(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,2,2,2,2]");
        try {
            int[] nums = new int[]{2, 2, 2, 2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findLengthOfLCIS(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}