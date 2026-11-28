package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Solution0056_Merge_Intervals {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        int st = intervals[0][0], ed = intervals[0][1];
        List<int[]> ans = new ArrayList<>();
        for (int i = 1; i < intervals.length; ++i) {
            int s = intervals[i][0], e = intervals[i][1];
            if (ed < s) {
                ans.add(new int[] {st, ed});
                st = s;
                ed = e;
            } else {
                ed = Math.max(ed, e);
            }
        }
        ans.add(new int[] {st, ed});
        return ans.toArray(new int[ans.size()][]);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0056_Merge_Intervals _tcSol = new Solution0056_Merge_Intervals();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "intervals = [[1,3],[2,6],[8,10],[15,18]]");
        try {
            int[][] intervals = new int[][]{new int[]{1, 3}, new int[]{2, 6}, new int[]{8, 10}, new int[]{15, 18}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.merge(intervals)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,6],[8,10],[15,18]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "intervals = [[1,4],[4,5]]");
        try {
            int[][] intervals = new int[][]{new int[]{1, 4}, new int[]{4, 5}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.merge(intervals)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,5]]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "intervals = [[4,7],[1,4]]");
        try {
            int[][] intervals = new int[][]{new int[]{4, 7}, new int[]{1, 4}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.merge(intervals)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,7]]");
        System.out.println();
    }
}