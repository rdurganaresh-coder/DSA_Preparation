package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.List;

class Solution1557_Minimum_Number_of_Vertices_to_Reach_All_Nodes {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        var cnt = new int[n];
        for (var e : edges) {
            ++cnt[e.get(1)];
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (cnt[i] == 0) {
                ans.add(i);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1557_Minimum_Number_of_Vertices_to_Reach_All_Nodes _tcSol = new Solution1557_Minimum_Number_of_Vertices_to_Reach_All_Nodes();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 6, edges = [[0,1],[0,2],[2,5],[3,4],[4,2]]");
        try {
            int n = 6;
            List<List<Integer>> edges = LeetCodeUtils.list(LeetCodeUtils.list(0, 1), LeetCodeUtils.list(0, 2), LeetCodeUtils.list(2, 5), LeetCodeUtils.list(3, 4), LeetCodeUtils.list(4, 2));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSmallestSetOfVertices(n, edges)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 5, edges = [[0,1],[2,1],[3,1],[1,4],[2,4]]");
        try {
            int n = 5;
            List<List<Integer>> edges = LeetCodeUtils.list(LeetCodeUtils.list(0, 1), LeetCodeUtils.list(2, 1), LeetCodeUtils.list(3, 1), LeetCodeUtils.list(1, 4), LeetCodeUtils.list(2, 4));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSmallestSetOfVertices(n, edges)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,2,3]");
        System.out.println();
    }
}