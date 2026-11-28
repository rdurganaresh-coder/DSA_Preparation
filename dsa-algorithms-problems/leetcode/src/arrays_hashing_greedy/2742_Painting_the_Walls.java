package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2742_Painting_the_Walls {
    private int n;
    private int[] cost;
    private int[] time;
    private Integer[][] f;

    public int paintWalls(int[] cost, int[] time) {
        n = cost.length;
        this.cost = cost;
        this.time = time;
        f = new Integer[n][n << 1 | 1];
        return dfs(0, n);
    }

    private int dfs(int i, int j) {
        if (n - i <= j - n) {
            return 0;
        }
        if (i >= n) {
            return 1 << 30;
        }
        if (f[i][j] == null) {
            f[i][j] = Math.min(dfs(i + 1, j + time[i]) + cost[i], dfs(i + 1, j - 1));
        }
        return f[i][j];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2742_Painting_the_Walls _tcSol = new Solution2742_Painting_the_Walls();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "cost = [1,2,3,2], time = [1,2,3,2]");
        try {
            int[] cost = new int[]{1, 2, 3, 2};
            int[] time = new int[]{1, 2, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.paintWalls(cost, time)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "cost = [2,3,4,2], time = [1,1,1,1]");
        try {
            int[] cost = new int[]{2, 3, 4, 2};
            int[] time = new int[]{1, 1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.paintWalls(cost, time)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}