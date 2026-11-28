package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1743_Restore_the_Array_From_Adjacent_Pairs {
    public int[] restoreArray(int[][] adjacentPairs) {
        int n = adjacentPairs.length + 1;
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int[] e : adjacentPairs) {
            int a = e[0], b = e[1];
            g.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
            g.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
        }
        int[] ans = new int[n];
        for (Map.Entry<Integer, List<Integer>> entry : g.entrySet()) {
            if (entry.getValue().size() == 1) {
                ans[0] = entry.getKey();
                ans[1] = entry.getValue().get(0);
                break;
            }
        }
        for (int i = 2; i < n; ++i) {
            List<Integer> v = g.get(ans[i - 1]);
            ans[i] = v.get(1) == ans[i - 2] ? v.get(0) : v.get(1);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1743_Restore_the_Array_From_Adjacent_Pairs _tcSol = new Solution1743_Restore_the_Array_From_Adjacent_Pairs();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "adjacentPairs = [[2,1],[3,4],[3,2]]");
        try {
            int[][] adjacentPairs = new int[][]{new int[]{2, 1}, new int[]{3, 4}, new int[]{3, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.restoreArray(adjacentPairs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2,3,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "adjacentPairs = [[4,-2],[1,4],[-3,1]]");
        try {
            int[][] adjacentPairs = new int[][]{new int[]{4, -2}, new int[]{1, 4}, new int[]{-3, 1}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.restoreArray(adjacentPairs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[-2,4,1,-3]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "adjacentPairs = [[100000,-100000]]");
        try {
            int[][] adjacentPairs = new int[][]{new int[]{100000, -100000}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.restoreArray(adjacentPairs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[100000,-100000]");
        System.out.println();
    }
}