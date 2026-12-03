import util.*;

class Solution3349_Adjacent_Increasing_Subarrays_Detection_I {
    public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
        int mx = 0, pre = 0, cur = 0;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            ++cur;
            if (i == n - 1 || nums.get(i) >= nums.get(i + 1)) {
                mx = Math.max(mx, Math.max(cur / 2, Math.min(pre, cur)));
                pre = cur;
                cur = 0;
            }
        }
        return mx >= k;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3349_Adjacent_Increasing_Subarrays_Detection_I _tcSol = new Solution3349_Adjacent_Increasing_Subarrays_Detection_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,5,7,8,9,2,3,4,3,1], k = 3");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 5, 7, 8, 9, 2, 3, 4, 3, 1);
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasIncreasingSubarrays(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,4,4,4,4,5,6,7], k = 5");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 2, 3, 4, 4, 4, 4, 5, 6, 7);
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasIncreasingSubarrays(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
