package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3007_Maximum_Number_That_Sum_of_the_Prices_Is_Less_Than_or_Equal_to_K {
    private int x;
    private long num;
    private Long[][] f;

    public long findMaximumNumber(long k, int x) {
        this.x = x;
        long l = 1, r = (long) 1e17;
        while (l < r) {
            long mid = (l + r + 1) >>> 1;
            num = mid;
            f = new Long[65][65];
            int pos = 64 - Long.numberOfLeadingZeros(mid);
            if (dfs(pos, 0, true) <= k) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    private long dfs(int pos, int cnt, boolean limit) {
        if (pos == 0) {
            return cnt;
        }
        if (!limit && f[pos][cnt] != null) {
            return f[pos][cnt];
        }
        long ans = 0;
        int up = limit ? (int) (num >> (pos - 1) & 1) : 1;
        for (int i = 0; i <= up; ++i) {
            ans += dfs(pos - 1, cnt + (i == 1 && pos % x == 0 ? 1 : 0), limit && i == up);
        }
        if (!limit) {
            f[pos][cnt] = ans;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3007_Maximum_Number_That_Sum_of_the_Prices_Is_Less_Than_or_Equal_to_K _tcSol = new Solution3007_Maximum_Number_That_Sum_of_the_Prices_Is_Less_Than_or_Equal_to_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "k = 9, x = 1");
        try {
            long k = 9L;
            int x = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaximumNumber(k, x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "k = 7, x = 2");
        try {
            long k = 7L;
            int x = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaximumNumber(k, x)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();
    }
}