package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0956_Tallest_Billboard_2 {
    public int tallestBillboard(int[] rods) {
        int n = rods.length;
        int s = 0;
        for (int x : rods) {
            s += x;
        }
        int[][] f = new int[n + 1][s + 1];
        for (var e : f) {
            Arrays.fill(e, -(1 << 30));
        }
        f[0][0] = 0;
        for (int i = 1, t = 0; i <= n; ++i) {
            int x = rods[i - 1];
            t += x;
            for (int j = 0; j <= t; ++j) {
                f[i][j] = f[i - 1][j];
                if (j >= x) {
                    f[i][j] = Math.max(f[i][j], f[i - 1][j - x]);
                }
                if (j + x <= t) {
                    f[i][j] = Math.max(f[i][j], f[i - 1][j + x] + x);
                }
                if (j < x) {
                    f[i][j] = Math.max(f[i][j], f[i - 1][x - j] + x - j);
                }
            }
        }
        return f[n][0];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0956_Tallest_Billboard_2 _tcSol = new Solution0956_Tallest_Billboard_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "rods = [1,2,3,6]");
        try {
            int[] rods = new int[]{1, 2, 3, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.tallestBillboard(rods)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "rods = [1,2,3,4,5,6]");
        try {
            int[] rods = new int[]{1, 2, 3, 4, 5, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.tallestBillboard(rods)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "rods = [1,2]");
        try {
            int[] rods = new int[]{1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.tallestBillboard(rods)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}