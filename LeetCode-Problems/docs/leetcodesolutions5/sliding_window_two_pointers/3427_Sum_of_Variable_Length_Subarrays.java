import util.*;

class Solution3427_Sum_of_Variable_Length_Subarrays {
    public int subarraySum(int[] nums) {
        int n = nums.length;
        int[] s = new int[n + 1];
        for (int i = 1; i <= n; ++i) {
            s[i] = s[i - 1] + nums[i - 1];
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            ans += s[i + 1] - s[Math.max(0, i - nums[i])];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3427_Sum_of_Variable_Length_Subarrays _tcSol = new Solution3427_Sum_of_Variable_Length_Subarrays();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,3,1]");
        try {
            int[] nums = new int[]{2, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subarraySum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "11");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,1,1,2]");
        try {
            int[] nums = new int[]{3, 1, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subarraySum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "13");
        System.out.println();
    }
}
