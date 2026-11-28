package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution2902_Count_of_Sub_Multisets_With_Bounded_Sum {
    static final int MOD = 1_000_000_007;
    public int countSubMultisets(List<Integer> nums, int l, int r) {
        Map<Integer, Integer> count = new HashMap<>();
        int total = 0;
        for (int num : nums) {
            total += num;
            if (num <= r) {
                count.merge(num, 1, Integer::sum);
            }
        }
        if (total < l) {
            return 0;
        }
        r = Math.min(r, total);
        int[] dp = new int[r + 1];
        dp[0] = count.getOrDefault(0, 0) + 1;
        count.remove(Integer.valueOf(0));
        int sum = 0;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            int num = e.getKey();
            int c = e.getValue();
            sum = Math.min(sum + c * num, r);
            // prefix part
            // dp[i] = dp[i] + dp[i - num] + ... + dp[i - c*num] + dp[i-(c+1)*num] + ... + dp[i %
            // num]
            for (int i = num; i <= sum; i++) {
                dp[i] = (dp[i] + dp[i - num]) % MOD;
            }
            int temp = (c + 1) * num;
            // correction part
            // subtract dp[i - (freq + 1) * num] to the end part.
            // leves dp[i] = dp[i] + dp[i-num] +...+ dp[i - c*num];
            for (int i = sum; i >= temp; i--) {
                dp[i] = (dp[i] - dp[i - temp] + MOD) % MOD;
            }
        }
        int ans = 0;
        for (int i = l; i <= r; i++) {
            ans += dp[i];
            ans %= MOD;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2902_Count_of_Sub_Multisets_With_Bounded_Sum _tcSol = new Solution2902_Count_of_Sub_Multisets_With_Bounded_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,2,3], l = 6, r = 6");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 2, 2, 3);
            int l = 6;
            int r = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubMultisets(nums, l, r)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,1,4,2,7], l = 1, r = 5");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 1, 4, 2, 7);
            int l = 1;
            int r = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubMultisets(nums, l, r)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,1,3,5,2], l = 3, r = 5");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 2, 1, 3, 5, 2);
            int l = 3;
            int r = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countSubMultisets(nums, l, r)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();
    }
}