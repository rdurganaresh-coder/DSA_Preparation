package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2140_Solving_Questions_With_Brainpower {
    private int n;
    private Long[] f;
    private int[][] questions;

    public long mostPoints(int[][] questions) {
        n = questions.length;
        f = new Long[n];
        this.questions = questions;
        return dfs(0);
    }

    private long dfs(int i) {
        if (i >= n) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        int p = questions[i][0], b = questions[i][1];
        return f[i] = Math.max(p + dfs(i + b + 1), dfs(i + 1));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2140_Solving_Questions_With_Brainpower _tcSol = new Solution2140_Solving_Questions_With_Brainpower();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "questions = [[3,2],[4,3],[4,4],[2,5]]");
        try {
            int[][] questions = new int[][]{new int[]{3, 2}, new int[]{4, 3}, new int[]{4, 4}, new int[]{2, 5}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mostPoints(questions)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "questions = [[1,1],[2,2],[3,3],[4,4],[5,5]]");
        try {
            int[][] questions = new int[][]{new int[]{1, 1}, new int[]{2, 2}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 5}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mostPoints(questions)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}
