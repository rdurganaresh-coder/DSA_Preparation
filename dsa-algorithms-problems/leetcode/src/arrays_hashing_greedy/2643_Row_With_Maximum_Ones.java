package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2643_Row_With_Maximum_Ones {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int[] ans = new int[2];
        for (int i = 0; i < mat.length; ++i) {
            int cnt = 0;
            for (int x : mat[i]) {
                cnt += x;
            }
            if (ans[1] < cnt) {
                ans[0] = i;
                ans[1] = cnt;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2643_Row_With_Maximum_Ones _tcSol = new Solution2643_Row_With_Maximum_Ones();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "mat = [[0,1],[1,0]]");
        try {
            int[][] mat = new int[][]{new int[]{0, 1}, new int[]{1, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rowAndMaximumOnes(mat)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "mat = [[0,0,0],[0,1,1]]");
        try {
            int[][] mat = new int[][]{new int[]{0, 0, 0}, new int[]{0, 1, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rowAndMaximumOnes(mat)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "mat = [[0,0],[1,1],[0,0]]");
        try {
            int[][] mat = new int[][]{new int[]{0, 0}, new int[]{1, 1}, new int[]{0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rowAndMaximumOnes(mat)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2]");
        System.out.println();
    }
}
