package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1128_Number_of_Equivalent_Domino_Pairs {
    public int numEquivDominoPairs(int[][] dominoes) {
        int[] cnt = new int[100];
        int ans = 0;
        for (var e : dominoes) {
            int x = e[0] < e[1] ? e[0] * 10 + e[1] : e[1] * 10 + e[0];
            ans += cnt[x]++;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1128_Number_of_Equivalent_Domino_Pairs _tcSol = new Solution1128_Number_of_Equivalent_Domino_Pairs();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "dominoes = [[1,2],[2,1],[3,4],[5,6]]");
        try {
            int[][] dominoes = new int[][]{new int[]{1, 2}, new int[]{2, 1}, new int[]{3, 4}, new int[]{5, 6}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numEquivDominoPairs(dominoes)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "dominoes = [[1,2],[1,2],[1,1],[1,2],[2,2]]");
        try {
            int[][] dominoes = new int[][]{new int[]{1, 2}, new int[]{1, 2}, new int[]{1, 1}, new int[]{1, 2}, new int[]{2, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numEquivDominoPairs(dominoes)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}