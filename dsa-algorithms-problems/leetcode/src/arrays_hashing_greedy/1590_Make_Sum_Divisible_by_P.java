package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1590_Make_Sum_Divisible_by_P {
    public int minSubarray(int[] nums, int p) {
        int k = 0;
        for (int x : nums) {
            k = (k + x) % p;
        }
        if (k == 0) {
            return 0;
        }
        Map<Integer, Integer> last = new HashMap<>();
        last.put(0, -1);
        int n = nums.length;
        int ans = n;
        int cur = 0;
        for (int i = 0; i < n; ++i) {
            cur = (cur + nums[i]) % p;
            int target = (cur - k + p) % p;
            if (last.containsKey(target)) {
                ans = Math.min(ans, i - last.get(target));
            }
            last.put(cur, i);
        }
        return ans == n ? -1 : ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1590_Make_Sum_Divisible_by_P _tcSol = new Solution1590_Make_Sum_Divisible_by_P();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,1,4,2], p = 6");
        try {
            int[] nums = new int[]{3, 1, 4, 2};
            int p = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSubarray(nums, p)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [6,3,5,2], p = 9");
        try {
            int[] nums = new int[]{6, 3, 5, 2};
            int p = 9;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSubarray(nums, p)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,3], p = 3");
        try {
            int[] nums = new int[]{1, 2, 3};
            int p = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSubarray(nums, p)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}