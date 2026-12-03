import util.*;

class Solution1493_Longest_Subarray_of_1_s_After_Deleting_One_Element_2 {
    public int longestSubarray(int[] nums) {
        int ans = 0, n = nums.length;
        for (int i = 0, j = 0, cnt = 0; i < n; ++i) {
            cnt += nums[i] ^ 1;
            while (cnt > 1) {
                cnt -= nums[j++] ^ 1;
            }
            ans = Math.max(ans, i - j);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1493_Longest_Subarray_of_1_s_After_Deleting_One_Element_2 _tcSol = new Solution1493_Longest_Subarray_of_1_s_After_Deleting_One_Element_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,1,0,1]");
        try {
            int[] nums = new int[]{1, 1, 0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSubarray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0,1,1,1,0,1,1,0,1]");
        try {
            int[] nums = new int[]{0, 1, 1, 1, 0, 1, 1, 0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSubarray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,1,1]");
        try {
            int[] nums = new int[]{1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSubarray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}