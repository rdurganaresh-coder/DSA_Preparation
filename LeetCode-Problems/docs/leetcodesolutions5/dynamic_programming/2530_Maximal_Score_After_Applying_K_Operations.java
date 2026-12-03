import util.*;

class Solution2530_Maximal_Score_After_Applying_K_Operations {
    public long maxKelements(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int v : nums) {
            pq.offer(v);
        }
        long ans = 0;
        while (k-- > 0) {
            int v = pq.poll();
            ans += v;
            pq.offer((v + 2) / 3);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2530_Maximal_Score_After_Applying_K_Operations _tcSol = new Solution2530_Maximal_Score_After_Applying_K_Operations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [10,10,10,10,10], k = 5");
        try {
            int[] nums = new int[]{10, 10, 10, 10, 10};
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxKelements(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "50");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,10,3,3,3], k = 3");
        try {
            int[] nums = new int[]{1, 10, 3, 3, 3};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxKelements(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "17");
        System.out.println();
    }
}