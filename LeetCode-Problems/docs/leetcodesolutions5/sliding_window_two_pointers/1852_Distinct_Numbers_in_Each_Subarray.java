import util.*;

class Solution1852_Distinct_Numbers_in_Each_Subarray {
    public int[] distinctNumbers(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int i = 0; i < k; ++i) {
            cnt.merge(nums[i], 1, Integer::sum);
        }
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        ans[0] = cnt.size();
        for (int i = k; i < n; ++i) {
            cnt.merge(nums[i], 1, Integer::sum);
            if (cnt.merge(nums[i - k], -1, Integer::sum) == 0) {
                cnt.remove(nums[i - k]);
            }
            ans[i - k + 1] = cnt.size();
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1852_Distinct_Numbers_in_Each_Subarray _tcSol = new Solution1852_Distinct_Numbers_in_Each_Subarray();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,2,2,1,3], k = 3");
        try {
            int[] nums = new int[]{1, 2, 3, 2, 2, 1, 3};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distinctNumbers(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,2,2,2,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1,1,1,2,3,4], k = 4");
        try {
            int[] nums = new int[]{1, 1, 1, 1, 2, 3, 4};
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distinctNumbers(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,4]");
        System.out.println();
    }
}