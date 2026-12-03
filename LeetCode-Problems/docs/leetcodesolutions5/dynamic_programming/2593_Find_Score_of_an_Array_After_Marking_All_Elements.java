import util.*;

class Solution2593_Find_Score_of_an_Array_After_Marking_All_Elements {
    public long findScore(int[] nums) {
        int n = nums.length;
        boolean[] vis = new boolean[n];
        PriorityQueue<int[]> q
            = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        for (int i = 0; i < n; ++i) {
            q.offer(new int[] {nums[i], i});
        }
        long ans = 0;
        while (!q.isEmpty()) {
            var p = q.poll();
            ans += p[0];
            vis[p[1]] = true;
            for (int j : List.of(p[1] - 1, p[1] + 1)) {
                if (j >= 0 && j < n) {
                    vis[j] = true;
                }
            }
            while (!q.isEmpty() && vis[q.peek()[1]]) {
                q.poll();
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2593_Find_Score_of_an_Array_After_Marking_All_Elements _tcSol = new Solution2593_Find_Score_of_an_Array_After_Marking_All_Elements();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,1,3,4,5,2]");
        try {
            int[] nums = new int[]{2, 1, 3, 4, 5, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findScore(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,3,5,1,3,2]");
        try {
            int[] nums = new int[]{2, 3, 5, 1, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findScore(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}