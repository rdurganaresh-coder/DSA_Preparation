package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution3528_Unit_Conversion_I {
    private final int mod = (int) 1e9 + 7;
    private List<int[]>[] g;
    private int[] ans;
    private int n;

    public int[] baseUnitConversions(int[][] conversions) {
        n = conversions.length + 1;
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        ans = new int[n];
        for (var e : conversions) {
            g[e[0]].add(new int[] {e[1], e[2]});
        }
        dfs(0, 1);
        return ans;
    }

    private void dfs(int s, long mul) {
        ans[s] = (int) mul;
        for (var e : g[s]) {
            dfs(e[0], mul * e[1] % mod);
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3528_Unit_Conversion_I _tcSol = new Solution3528_Unit_Conversion_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "conversions = [[0,1,2],[1,2,3]]");
        try {
            int[][] conversions = new int[][]{new int[]{0, 1, 2}, new int[]{1, 2, 3}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.baseUnitConversions(conversions)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,6]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "conversions = [[0,1,2],[0,2,3],[1,3,4],[1,4,5],[2,5,2],[4,6,3],[5,7,4]]");
        try {
            int[][] conversions = new int[][]{new int[]{0, 1, 2}, new int[]{0, 2, 3}, new int[]{1, 3, 4}, new int[]{1, 4, 5}, new int[]{2, 5, 2}, new int[]{4, 6, 3}, new int[]{5, 7, 4}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.baseUnitConversions(conversions)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,8,10,6,30,24]");
        System.out.println();
    }
}
