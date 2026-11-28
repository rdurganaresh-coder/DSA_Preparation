package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0887_Super_Egg_Drop_2 {
    public int superEggDrop(int k, int n) {
        int[][] f = new int[n + 1][k + 1];
        for (int i = 1; i <= n; ++i) {
            f[i][1] = i;
        }
        for (int i = 1; i <= n; ++i) {
            for (int j = 2; j <= k; ++j) {
                int l = 1, r = i;
                while (l < r) {
                    int mid = (l + r + 1) >> 1;
                    int a = f[mid - 1][j - 1];
                    int b = f[i - mid][j];
                    if (a <= b) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                f[i][j] = Math.max(f[l - 1][j - 1], f[i - l][j]) + 1;
            }
        }
        return f[n][k];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0887_Super_Egg_Drop_2 _tcSol = new Solution0887_Super_Egg_Drop_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "k = 1, n = 2");
        try {
            int k = 1;
            int n = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.superEggDrop(k, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "k = 2, n = 6");
        try {
            int k = 2;
            int n = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.superEggDrop(k, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "k = 3, n = 14");
        try {
            int k = 3;
            int n = 14;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.superEggDrop(k, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}