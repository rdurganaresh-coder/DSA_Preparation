import util.*;

class Solution3350_Adjacent_Increasing_Subarrays_Detection_II {
    public int maxIncreasingSubarrays(List<Integer> nums) {
        int ans = 0, pre = 0, cur = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            ++cur;
            if (i == n - 1 || nums.get(i) >= nums.get(i + 1)) {
                ans = Math.max(ans, Math.max(cur / 2, Math.min(pre, cur)));
                pre = cur;
                cur = 0;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3350_Adjacent_Increasing_Subarrays_Detection_II _tcSol = new Solution3350_Adjacent_Increasing_Subarrays_Detection_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,5,7,8,9,2,3,4,3,1]");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 5, 7, 8, 9, 2, 3, 4, 3, 1);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxIncreasingSubarrays(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,4,4,4,4,5,6,7]");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 2, 3, 4, 4, 4, 4, 5, 6, 7);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxIncreasingSubarrays(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}
