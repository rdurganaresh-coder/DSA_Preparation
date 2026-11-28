package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2927_Distribute_Candies_Among_Children_III {
    public long distributeCandies(int n, int limit) {
        if (n > 3 * limit) {
            return 0;
        }
        long ans = comb2(n + 2);
        if (n > limit) {
            ans -= 3 * comb2(n - limit + 1);
        }
        if (n - 2 >= 2 * limit) {
            ans += 3 * comb2(n - 2 * limit);
        }
        return ans;
    }

    private long comb2(int n) {
        return 1L * n * (n - 1) / 2;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2927_Distribute_Candies_Among_Children_III _tcSol = new Solution2927_Distribute_Candies_Among_Children_III();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 5, limit = 2");
        try {
            int n = 5;
            int limit = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distributeCandies(n, limit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 3, limit = 3");
        try {
            int n = 3;
            int limit = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distributeCandies(n, limit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();
    }
}