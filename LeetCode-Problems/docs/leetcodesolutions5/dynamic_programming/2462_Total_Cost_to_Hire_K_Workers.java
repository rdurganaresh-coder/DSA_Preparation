import util.*;

class Solution2462_Total_Cost_to_Hire_K_Workers {
    public long totalCost(int[] costs, int k, int candidates) {
        int n = costs.length;
        long ans = 0;
        if (candidates * 2 >= n) {
            Arrays.sort(costs);
            for (int i = 0; i < k; ++i) {
                ans += costs[i];
            }
            return ans;
        }
        PriorityQueue<int[]> pq
            = new PriorityQueue<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        for (int i = 0; i < candidates; ++i) {
            pq.offer(new int[] {costs[i], i});
            pq.offer(new int[] {costs[n - i - 1], n - i - 1});
        }
        int l = candidates, r = n - candidates - 1;
        while (k-- > 0) {
            var p = pq.poll();
            ans += p[0];
            if (l > r) {
                continue;
            }
            if (p[1] < l) {
                pq.offer(new int[] {costs[l], l++});
            } else {
                pq.offer(new int[] {costs[r], r--});
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2462_Total_Cost_to_Hire_K_Workers _tcSol = new Solution2462_Total_Cost_to_Hire_K_Workers();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "costs = [17,12,10,2,7,2,11,20,8], k = 3, candidates = 4");
        try {
            int[] costs = new int[]{17, 12, 10, 2, 7, 2, 11, 20, 8};
            int k = 3;
            int candidates = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.totalCost(costs, k, candidates)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "11");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "costs = [1,2,4,1], k = 3, candidates = 3");
        try {
            int[] costs = new int[]{1, 2, 4, 1};
            int k = 3;
            int candidates = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.totalCost(costs, k, candidates)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}