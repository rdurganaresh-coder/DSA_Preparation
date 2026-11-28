package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0474_Ones_and_Zeroes {
    public int findMaxForm(String[] strs, int m, int n) {
        int sz = strs.length;
        int[][][] f = new int[sz + 1][m + 1][n + 1];
        for (int i = 1; i <= sz; ++i) {
            int[] cnt = count(strs[i - 1]);
            for (int j = 0; j <= m; ++j) {
                for (int k = 0; k <= n; ++k) {
                    f[i][j][k] = f[i - 1][j][k];
                    if (j >= cnt[0] && k >= cnt[1]) {
                        f[i][j][k] = Math.max(f[i][j][k], f[i - 1][j - cnt[0]][k - cnt[1]] + 1);
                    }
                }
            }
        }
        return f[sz][m][n];
    }

    private int[] count(String s) {
        int[] cnt = new int[2];
        for (int i = 0; i < s.length(); ++i) {
            ++cnt[s.charAt(i) - '0'];
        }
        return cnt;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0474_Ones_and_Zeroes _tcSol = new Solution0474_Ones_and_Zeroes();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "strs = [\"10\",\"0001\",\"111001\",\"1\",\"0\"], m = 5, n = 3");
        try {
            String[] strs = new String[]{"10", "0001", "111001", "1", "0"};
            int m = 5;
            int n = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaxForm(strs, m, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "strs = [\"10\",\"0\",\"1\"], m = 1, n = 1");
        try {
            String[] strs = new String[]{"10", "0", "1"};
            int m = 1;
            int n = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaxForm(strs, m, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}