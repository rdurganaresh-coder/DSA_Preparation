package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2445_Number_of_Nodes_With_Value_One {
    private int[] tree;

    public int numberOfNodes(int n, int[] queries) {
        tree = new int[n + 1];
        int[] cnt = new int[n + 1];
        for (int v : queries) {
            ++cnt[v];
        }
        for (int i = 0; i < n + 1; ++i) {
            if (cnt[i] % 2 == 1) {
                dfs(i);
            }
        }
        int ans = 0;
        for (int i = 0; i < n + 1; ++i) {
            ans += tree[i];
        }
        return ans;
    }

    private void dfs(int i) {
        if (i >= tree.length) {
            return;
        }
        tree[i] ^= 1;
        dfs(i << 1);
        dfs(i << 1 | 1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2445_Number_of_Nodes_With_Value_One _tcSol = new Solution2445_Number_of_Nodes_With_Value_One();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 5 , queries = [1,2,5]");
        try {
            int n = 5;
            int[] queries = new int[]{1, 2, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfNodes(n, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 3, queries = [2,3,3]");
        try {
            int n = 3;
            int[] queries = new int[]{2, 3, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfNodes(n, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}