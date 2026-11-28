package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class UnionFind1101_2 {
    private int[] p;
    private int[] size;

    public UnionFind1101_2(int n) {
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    public boolean union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }
}

class Solution1101_The_Earliest_Moment_When_Everyone_Become_Friends_2 {
    public int earliestAcq(int[][] logs, int n) {
        Arrays.sort(logs, (a, b) -> a[0] - b[0]);
        UnionFind1101_2 uf = new UnionFind1101_2(n);
        for (int[] log : logs) {
            int t = log[0], x = log[1], y = log[2];
            if (uf.union(x, y) && --n == 1) {
                return t;
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1101_The_Earliest_Moment_When_Everyone_Become_Friends_2 _tcSol = new Solution1101_The_Earliest_Moment_When_Everyone_Become_Friends_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "logs = [[20190101,0,1],[20190104,3,4],[20190107,2,3],[20190211,1,5],[20190224,2,4],[20190301,0,3],[20190312,1,2],[20190322,4,5]], n = 6");
        try {
            int[][] logs = new int[][]{new int[]{20190101, 0, 1}, new int[]{20190104, 3, 4}, new int[]{20190107, 2, 3}, new int[]{20190211, 1, 5}, new int[]{20190224, 2, 4}, new int[]{20190301, 0, 3}, new int[]{20190312, 1, 2}, new int[]{20190322, 4, 5}};
            int n = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.earliestAcq(logs, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20190301");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "logs = [[0,2,0],[1,0,1],[3,0,3],[4,1,2],[7,3,1]], n = 4");
        try {
            int[][] logs = new int[][]{new int[]{0, 2, 0}, new int[]{1, 0, 1}, new int[]{3, 0, 3}, new int[]{4, 1, 2}, new int[]{7, 3, 1}};
            int n = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.earliestAcq(logs, n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}