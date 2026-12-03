import util.*;

class Solution3392_Count_Subarrays_of_Length_Three_With_a_Condition {
    public int countSubarrays(int[] nums) {
        int ans = 0;
        for (int i = 1; i + 1 < nums.length; ++i) {
            if ((nums[i - 1] + nums[i + 1]) * 2 == nums[i]) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3392_Count_Subarrays_of_Length_Three_With_a_Condition _tcSol = new Solution3392_Count_Subarrays_of_Length_Three_With_a_Condition();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,1,4,1]");
        try {
            int[] nums = new int[]{1, 2, 1, 4, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubarrays(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1,1]");
        try {
            int[] nums = new int[]{1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubarrays(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
