import util.*;

class Solution3101_Count_Alternating_Subarrays {
    public long countAlternatingSubarrays(int[] nums) {
        long ans = 1, s = 1;
        for (int i = 1; i < nums.length; ++i) {
            s = nums[i] != nums[i - 1] ? s + 1 : 1;
            ans += s;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3101_Count_Alternating_Subarrays _tcSol = new Solution3101_Count_Alternating_Subarrays();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,1,1,1]");
        try {
            int[] nums = new int[]{0, 1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countAlternatingSubarrays(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,0,1,0]");
        try {
            int[] nums = new int[]{1, 0, 1, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countAlternatingSubarrays(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();
    }
}