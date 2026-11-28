package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2589_Minimum_Time_to_Complete_All_Tasks {
    public int findMinimumTime(int[][] tasks) {
        Arrays.sort(tasks, (a, b) -> a[1] - b[1]);
        int[] vis = new int[2010];
        int ans = 0;
        for (var task : tasks) {
            int start = task[0], end = task[1], duration = task[2];
            for (int i = start; i <= end; ++i) {
                duration -= vis[i];
            }
            for (int i = end; i >= start && duration > 0; --i) {
                if (vis[i] == 0) {
                    --duration;
                    ans += vis[i] = 1;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2589_Minimum_Time_to_Complete_All_Tasks _tcSol = new Solution2589_Minimum_Time_to_Complete_All_Tasks();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "tasks = [[2,3,1],[4,5,1],[1,5,2]]");
        try {
            int[][] tasks = new int[][]{new int[]{2, 3, 1}, new int[]{4, 5, 1}, new int[]{1, 5, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinimumTime(tasks)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "tasks = [[1,3,2],[2,5,3],[5,6,2]]");
        try {
            int[][] tasks = new int[][]{new int[]{1, 3, 2}, new int[]{2, 5, 3}, new int[]{5, 6, 2}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinimumTime(tasks)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}