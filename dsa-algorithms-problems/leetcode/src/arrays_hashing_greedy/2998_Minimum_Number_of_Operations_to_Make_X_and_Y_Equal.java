package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.HashMap;
import java.util.Map;

class Solution2998_Minimum_Number_of_Operations_to_Make_X_and_Y_Equal {
    private Map<Integer, Integer> f = new HashMap<>();
    private int y;

    public int minimumOperationsToMakeEqual(int x, int y) {
        this.y = y;
        return dfs(x);
    }

    private int dfs(int x) {
        if (y >= x) {
            return y - x;
        }
        if (f.containsKey(x)) {
            return f.get(x);
        }
        int ans = x - y;
        int a = x % 5 + 1 + dfs(x / 5);
        int b = 5 - x % 5 + 1 + dfs(x / 5 + 1);
        int c = x % 11 + 1 + dfs(x / 11);
        int d = 11 - x % 11 + 1 + dfs(x / 11 + 1);
        ans = Math.min(ans, Math.min(a, Math.min(b, Math.min(c, d))));
        f.put(x, ans);
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2998_Minimum_Number_of_Operations_to_Make_X_and_Y_Equal _tcSol = new Solution2998_Minimum_Number_of_Operations_to_Make_X_and_Y_Equal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "x = 26, y = 1");
        try {
            int x = 26;
            int y = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperationsToMakeEqual(x, y)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "x = 54, y = 2");
        try {
            int x = 54;
            int y = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperationsToMakeEqual(x, y)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "x = 25, y = 30");
        try {
            int x = 25;
            int y = 30;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperationsToMakeEqual(x, y)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}