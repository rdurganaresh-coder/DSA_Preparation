import util.*;

class Solution0974_Subarray_Sums_Divisible_by_K {
    public int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        cnt.put(0, 1);
        int ans = 0, s = 0;
        for (int x : nums) {
            s = ((s + x) % k + k) % k;
            ans += cnt.getOrDefault(s, 0);
            cnt.merge(s, 1, Integer::sum);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0974_Subarray_Sums_Divisible_by_K _tcSol = new Solution0974_Subarray_Sums_Divisible_by_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,5,0,-2,-3,1], k = 5");
        try {
            int[] nums = new int[]{4, 5, 0, -2, -3, 1};
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subarraysDivByK(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5], k = 9");
        try {
            int[] nums = new int[]{5};
            int k = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subarraysDivByK(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}