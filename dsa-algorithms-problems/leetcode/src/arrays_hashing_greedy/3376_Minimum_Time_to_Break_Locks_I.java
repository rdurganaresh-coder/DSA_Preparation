package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3376_Minimum_Time_to_Break_Locks_I {
    private List<Integer> strength;
    private Integer[] f;
    private int k;
    private int n;

    public int findMinimumTime(List<Integer> strength, int K) {
        n = strength.size();
        f = new Integer[1 << n];
        k = K;
        this.strength = strength;
        return dfs(0);
    }

    private int dfs(int i) {
        if (i == (1 << n) - 1) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        int cnt = Integer.bitCount(i);
        int x = 1 + cnt * k;
        f[i] = 1 << 30;
        for (int j = 0; j < n; ++j) {
            if ((i >> j & 1) == 0) {
                f[i] = Math.min(f[i], dfs(i | 1 << j) + (strength.get(j) + x - 1) / x);
            }
        }
        return f[i];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3376_Minimum_Time_to_Break_Locks_I _tcSol = new Solution3376_Minimum_Time_to_Break_Locks_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "strength = [3,4,1], k = 1");
        try {
            List<Integer> strength = LeetCodeUtils.list(3, 4, 1);
            int K = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinimumTime(strength, K)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "strength = [2,5,4], k = 2");
        try {
            List<Integer> strength = LeetCodeUtils.list(2, 5, 4);
            int K = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinimumTime(strength, K)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}
