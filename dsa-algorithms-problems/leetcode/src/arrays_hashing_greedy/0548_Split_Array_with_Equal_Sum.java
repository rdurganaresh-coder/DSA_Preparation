package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0548_Split_Array_with_Equal_Sum {
    public boolean splitArray(int[] nums) {
        int n = nums.length;
        int[] s = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
        }
        for (int j = 3; j < n - 3; ++j) {
            Set<Integer> seen = new HashSet<>();
            for (int i = 1; i < j - 1; ++i) {
                if (s[i] == s[j] - s[i + 1]) {
                    seen.add(s[i]);
                }
            }
            for (int k = j + 2; k < n - 1; ++k) {
                if (s[n] - s[k + 1] == s[k] - s[j + 1] && seen.contains(s[n] - s[k + 1])) {
                    return true;
                }
            }
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0548_Split_Array_with_Equal_Sum _tcSol = new Solution0548_Split_Array_with_Equal_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,1,2,1,2,1]");
        try {
            int[] nums = new int[]{1, 2, 1, 2, 1, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,1,2,1,2,1,2]");
        try {
            int[] nums = new int[]{1, 2, 1, 2, 1, 2, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.splitArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}