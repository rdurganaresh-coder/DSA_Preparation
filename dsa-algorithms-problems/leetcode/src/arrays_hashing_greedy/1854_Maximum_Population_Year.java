package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1854_Maximum_Population_Year {
    public int maximumPopulation(int[][] logs) {
        int[] d = new int[101];
        final int offset = 1950;
        for (var log : logs) {
            int a = log[0] - offset;
            int b = log[1] - offset;
            ++d[a];
            --d[b];
        }
        int s = 0, mx = 0;
        int j = 0;
        for (int i = 0; i < d.length; ++i) {
            s += d[i];
            if (mx < s) {
                mx = s;
                j = i;
            }
        }
        return j + offset;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1854_Maximum_Population_Year _tcSol = new Solution1854_Maximum_Population_Year();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "logs = [[1993,1999],[2000,2010]]");
        try {
            int[][] logs = new int[][]{new int[]{1993, 1999}, new int[]{2000, 2010}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumPopulation(logs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1993");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "logs = [[1950,1961],[1960,1971],[1970,1981]]");
        try {
            int[][] logs = new int[][]{new int[]{1950, 1961}, new int[]{1960, 1971}, new int[]{1970, 1981}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumPopulation(logs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1960");
        System.out.println();
    }
}