package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.PriorityQueue;

class Solution1086_High_Five {
    public int[][] highFive(int[][] items) {
        int size = 0;
        PriorityQueue[] s = new PriorityQueue[101];
        int n = 5;
        for (int[] item : items) {
            int i = item[0], score = item[1];
            if (s[i] == null) {
                ++size;
                s[i] = new PriorityQueue<>(n);
            }
            s[i].offer(score);
            if (s[i].size() > n) {
                s[i].poll();
            }
        }
        int[][] res = new int[size][2];
        int j = 0;
        for (int i = 0; i < 101; ++i) {
            if (s[i] == null) {
                continue;
            }
            int avg = sum(s[i]) / n;
            res[j][0] = i;
            res[j++][1] = avg;
        }
        return res;
    }

    private int sum(PriorityQueue<Integer> q) {
        int s = 0;
        while (!q.isEmpty()) {
            s += q.poll();
        }
        return s;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1086_High_Five _tcSol = new Solution1086_High_Five();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "items = [[1,91],[1,92],[2,93],[2,97],[1,60],[2,77],[1,65],[1,87],[1,100],[2,100],[2,76]]");
        try {
            int[][] items = new int[][]{new int[]{1, 91}, new int[]{1, 92}, new int[]{2, 93}, new int[]{2, 97}, new int[]{1, 60}, new int[]{2, 77}, new int[]{1, 65}, new int[]{1, 87}, new int[]{1, 100}, new int[]{2, 100}, new int[]{2, 76}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.highFive(items)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,87],[2,88]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "items = [[1,100],[7,100],[1,100],[7,100],[1,100],[7,100],[1,100],[7,100],[1,100],[7,100]]");
        try {
            int[][] items = new int[][]{new int[]{1, 100}, new int[]{7, 100}, new int[]{1, 100}, new int[]{7, 100}, new int[]{1, 100}, new int[]{7, 100}, new int[]{1, 100}, new int[]{7, 100}, new int[]{1, 100}, new int[]{7, 100}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.highFive(items)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,100],[7,100]]");
        System.out.println();
    }
}