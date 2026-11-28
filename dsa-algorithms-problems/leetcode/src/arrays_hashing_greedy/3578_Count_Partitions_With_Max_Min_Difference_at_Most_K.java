package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.TreeMap;

class Solution3578_Count_Partitions_With_Max_Min_Difference_at_Most_K {
    public int countPartitions(int[] nums, int k) {
        final int mod = (int) 1e9 + 7;
        TreeMap<Integer, Integer> sl = new TreeMap<>();
        int n = nums.length;
        int[] f = new int[n + 1];
        int[] g = new int[n + 1];
        f[0] = 1;
        g[0] = 1;
        int l = 1;
        for (int r = 1; r <= n; r++) {
            int x = nums[r - 1];
            sl.merge(x, 1, Integer::sum);
            while (sl.lastKey() - sl.firstKey() > k) {
                if (sl.merge(nums[l - 1], -1, Integer::sum) == 0) {
                    sl.remove(nums[l - 1]);
                }
                ++l;
            }
            f[r] = (g[r - 1] - (l >= 2 ? g[l - 2] : 0) + mod) % mod;
            g[r] = (g[r - 1] + f[r]) % mod;
        }
        return f[n];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3578_Count_Partitions_With_Max_Min_Difference_at_Most_K _tcSol = new Solution3578_Count_Partitions_With_Max_Min_Difference_at_Most_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [9,4,1,3,7], k = 4");
        try {
            int[] nums = new int[]{9, 4, 1, 3, 7};
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPartitions(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,3,4], k = 0");
        try {
            int[] nums = new int[]{3, 3, 4};
            int k = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPartitions(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}
