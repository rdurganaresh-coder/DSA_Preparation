package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.List;

class Solution2895_Minimum_Processing_Time {
    public int minProcessingTime(List<Integer> processorTime, List<Integer> tasks) {
        processorTime.sort((a, b) -> a - b);
        tasks.sort((a, b) -> a - b);
        int ans = 0, i = tasks.size() - 1;
        for (int t : processorTime) {
            ans = Math.max(ans, t + tasks.get(i));
            i -= 4;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2895_Minimum_Processing_Time _tcSol = new Solution2895_Minimum_Processing_Time();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "processorTime = [8,10], tasks = [2,2,3,1,8,7,4,5]");
        try {
            List<Integer> processorTime = LeetCodeUtils.list(8, 10);
            List<Integer> tasks = LeetCodeUtils.list(2, 2, 3, 1, 8, 7, 4, 5);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minProcessingTime(processorTime, tasks)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "16");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "processorTime = [10,20], tasks = [2,3,1,2,5,8,4,3]");
        try {
            List<Integer> processorTime = LeetCodeUtils.list(10, 20);
            List<Integer> tasks = LeetCodeUtils.list(2, 3, 1, 2, 5, 8, 4, 3);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minProcessingTime(processorTime, tasks)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "23");
        System.out.println();
    }
}