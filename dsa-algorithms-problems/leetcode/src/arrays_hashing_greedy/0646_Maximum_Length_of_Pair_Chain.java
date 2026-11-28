package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0646_Maximum_Length_of_Pair_Chain {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));
        int ans = 0, pre = Integer.MIN_VALUE;
        for (var p : pairs) {
            if (pre < p[0]) {
                ++ans;
                pre = p[1];
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0646_Maximum_Length_of_Pair_Chain _tcSol = new Solution0646_Maximum_Length_of_Pair_Chain();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "pairs = [[1,2],[2,3],[3,4]]");
        try {
            int[][] pairs = new int[][]{new int[]{1, 2}, new int[]{2, 3}, new int[]{3, 4}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findLongestChain(pairs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "pairs = [[1,2],[7,8],[4,5]]");
        try {
            int[][] pairs = new int[][]{new int[]{1, 2}, new int[]{7, 8}, new int[]{4, 5}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findLongestChain(pairs)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
