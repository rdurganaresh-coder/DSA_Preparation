package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.*;

class Solution2003_Smallest_Missing_Genetic_Value_in_Each_Subtree_2 {
    public int[] smallestMissingValueSubtree(int[] parents, int[] nums) {
        int n = nums.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        int idx = -1;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                g[parents[i]].add(i);
            }
            if (nums[i] == 1) {
                idx = i;
            }
        }
        int[] ans = new int[n];
        Arrays.fill(ans, 1);
        if (idx == -1) {
            return ans;
        }
        boolean[] vis = new boolean[n];
        boolean[] has = new boolean[n + 2];
        for (int i = 2; idx != -1; idx = parents[idx]) {
            dfs(g, vis, has, nums, idx);
            while (has[i]) {
                ++i;
            }
            ans[idx] = i;
        }
        return ans;
    }

    private void dfs(List<Integer>[] g, boolean[] vis, boolean[] has, int[] nums, int start) {
        Deque<Integer> stk = new ArrayDeque<>();
        stk.push(start);
        while (!stk.isEmpty()) {
            int i = stk.pop();
            if (vis[i]) {
                continue;
            }
            vis[i] = true;
            if (nums[i] < has.length) {
                has[nums[i]] = true;
            }
            for (int j : g[i]) {
                stk.push(j);
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2003_Smallest_Missing_Genetic_Value_in_Each_Subtree_2 _tcSol = new Solution2003_Smallest_Missing_Genetic_Value_in_Each_Subtree_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "parents = [-1,0,0,2], nums = [1,2,3,4]");
        try {
            int[] parents = new int[]{-1, 0, 0, 2};
            int[] nums = new int[]{1, 2, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestMissingValueSubtree(parents, nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,1,1,1]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "parents = [-1,0,1,0,3,3], nums = [5,4,6,2,1,3]");
        try {
            int[] parents = new int[]{-1, 0, 1, 0, 3, 3};
            int[] nums = new int[]{5, 4, 6, 2, 1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestMissingValueSubtree(parents, nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[7,1,1,4,2,1]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "parents = [-1,2,3,0,2,4,1], nums = [2,3,4,5,6,7,8]");
        try {
            int[] parents = new int[]{-1, 2, 3, 0, 2, 4, 1};
            int[] nums = new int[]{2, 3, 4, 5, 6, 7, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestMissingValueSubtree(parents, nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,1,1,1,1,1,1]");
        System.out.println();
    }
}
