package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution0624_Maximum_Distance_in_Arrays {
    public int maxDistance(List<List<Integer>> arrays) {
        int ans = 0;
        int mi = arrays.get(0).get(0);
        int mx = arrays.get(0).get(arrays.get(0).size() - 1);
        for (int i = 1; i < arrays.size(); ++i) {
            var arr = arrays.get(i);
            int a = Math.abs(arr.get(0) - mx);
            int b = Math.abs(arr.get(arr.size() - 1) - mi);
            ans = Math.max(ans, Math.max(a, b));
            mi = Math.min(mi, arr.get(0));
            mx = Math.max(mx, arr.get(arr.size() - 1));
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0624_Maximum_Distance_in_Arrays _tcSol = new Solution0624_Maximum_Distance_in_Arrays();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arrays = [[1,2,3],[4,5],[1,2,3]]");
        try {
            List<List<Integer>> arrays = LeetCodeUtils.list(LeetCodeUtils.list(1, 2, 3), LeetCodeUtils.list(4, 5), LeetCodeUtils.list(1, 2, 3));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxDistance(arrays)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arrays = [[1],[1]]");
        try {
            List<List<Integer>> arrays = LeetCodeUtils.list(LeetCodeUtils.list(1), LeetCodeUtils.list(1));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxDistance(arrays)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}