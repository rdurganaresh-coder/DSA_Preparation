package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0115_Distinct_Subsequences {
    public int numDistinct(String s, String t) {
        int m = s.length(), n = t.length();
        int[][] f = new int[m + 1][n + 1];
        for (int i = 0; i < m + 1; ++i) {
            f[i][0] = 1;
        }
        for (int i = 1; i < m + 1; ++i) {
            for (int j = 1; j < n + 1; ++j) {
                f[i][j] = f[i - 1][j];
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    f[i][j] += f[i - 1][j - 1];
                }
            }
        }
        return f[m][n];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0115_Distinct_Subsequences _tcSol = new Solution0115_Distinct_Subsequences();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"rabbbit\", t = \"rabbit\"");
        try {
            String s = "rabbbit";
            String t = "rabbit";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numDistinct(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"babgbag\", t = \"bag\"");
        try {
            String s = "babgbag";
            String t = "bag";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numDistinct(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}