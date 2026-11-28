package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0444_Sequence_Reconstruction {
    public boolean sequenceReconstruction(int[] nums, List<List<Integer>> sequences) {
        int n = nums.length;
        int[] indeg = new int[n];
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var seq : sequences) {
            for (int i = 1; i < seq.size(); ++i) {
                int a = seq.get(i - 1) - 1, b = seq.get(i) - 1;
                g[a].add(b);
                ++indeg[b];
            }
        }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            if (indeg[i] == 0) {
                q.offer(i);
            }
        }
        while (q.size() == 1) {
            int i = q.poll();
            for (int j : g[i]) {
                if (--indeg[j] == 0) {
                    q.offer(j);
                }
            }
        }
        return q.isEmpty();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0444_Sequence_Reconstruction _tcSol = new Solution0444_Sequence_Reconstruction();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3], sequences = [[1,2],[1,3]]");
        try {
            int[] nums = new int[]{1, 2, 3};
            List<List<Integer>> sequences = LeetCodeUtils.list(LeetCodeUtils.list(1, 2), LeetCodeUtils.list(1, 3));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sequenceReconstruction(nums, sequences)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3], sequences = [[1,2]]");
        try {
            int[] nums = new int[]{1, 2, 3};
            List<List<Integer>> sequences = LeetCodeUtils.list(LeetCodeUtils.list(1, 2));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sequenceReconstruction(nums, sequences)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,3], sequences = [[1,2],[1,3],[2,3]]");
        try {
            int[] nums = new int[]{1, 2, 3};
            List<List<Integer>> sequences = LeetCodeUtils.list(LeetCodeUtils.list(1, 2), LeetCodeUtils.list(1, 3), LeetCodeUtils.list(2, 3));
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sequenceReconstruction(nums, sequences)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}