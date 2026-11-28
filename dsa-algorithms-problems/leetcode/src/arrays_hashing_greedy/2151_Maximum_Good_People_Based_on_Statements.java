package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2151_Maximum_Good_People_Based_on_Statements {
    public int maximumGood(int[][] statements) {
        int ans = 0;
        for (int mask = 1; mask < 1 << statements.length; ++mask) {
            ans = Math.max(ans, check(mask, statements));
        }
        return ans;
    }

    private int check(int mask, int[][] statements) {
        int cnt = 0;
        int n = statements.length;
        for (int i = 0; i < n; ++i) {
            if (((mask >> i) & 1) == 1) {
                for (int j = 0; j < n; ++j) {
                    int v = statements[i][j];
                    if (v < 2 && ((mask >> j) & 1) != v) {
                        return 0;
                    }
                }
                ++cnt;
            }
        }
        return cnt;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2151_Maximum_Good_People_Based_on_Statements _tcSol = new Solution2151_Maximum_Good_People_Based_on_Statements();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "statements = [[2,1,2],[1,2,2],[2,0,2]]");
        try {
            int[][] statements = new int[][]{new int[]{2, 1, 2}, new int[]{1, 2, 2}, new int[]{2, 0, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumGood(statements)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "statements = [[2,0],[0,2]]");
        try {
            int[][] statements = new int[][]{new int[]{2, 0}, new int[]{0, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumGood(statements)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}