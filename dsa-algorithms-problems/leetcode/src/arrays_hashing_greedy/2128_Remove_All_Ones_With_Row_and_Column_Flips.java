package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2128_Remove_All_Ones_With_Row_and_Column_Flips {
    public boolean removeOnes(int[][] grid) {
        Set<String> s = new HashSet<>();
        int n = grid[0].length;
        for (var row : grid) {
            var cs = new char[n];
            for (int i = 0; i < n; ++i) {
                cs[i] = (char) (row[0] ^ row[i]);
            }
            s.add(String.valueOf(cs));
        }
        return s.size() == 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2128_Remove_All_Ones_With_Row_and_Column_Flips _tcSol = new Solution2128_Remove_All_Ones_With_Row_and_Column_Flips();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "grid = [[0,1,0],[1,0,1],[0,1,0]]");
        try {
            int[][] grid = new int[][]{new int[]{0, 1, 0}, new int[]{1, 0, 1}, new int[]{0, 1, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeOnes(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "grid = [[1,1,0],[0,0,0],[0,0,0]]");
        try {
            int[][] grid = new int[][]{new int[]{1, 1, 0}, new int[]{0, 0, 0}, new int[]{0, 0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeOnes(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "grid = [[0]]");
        try {
            int[][] grid = new int[][]{new int[]{0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.removeOnes(grid)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}