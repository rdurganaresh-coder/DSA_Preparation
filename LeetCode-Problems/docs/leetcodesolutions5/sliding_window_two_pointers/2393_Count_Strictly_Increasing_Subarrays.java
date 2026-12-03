import util.*;

class Solution2393_Count_Strictly_Increasing_Subarrays {
    public long countSubarrays(int[] nums) {
        long ans = 1, cnt = 1;
        for (int i = 1; i < nums.length; ++i) {
            if (nums[i - 1] < nums[i]) {
                ++cnt;
            } else {
                cnt = 1;
            }
            ans += cnt;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2393_Count_Strictly_Increasing_Subarrays _tcSol = new Solution2393_Count_Strictly_Increasing_Subarrays();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,3,5,4,4,6]");
        try {
            int[] nums = new int[]{1, 3, 5, 4, 4, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubarrays(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,4,5]");
        try {
            int[] nums = new int[]{1, 2, 3, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubarrays(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();
    }
}
