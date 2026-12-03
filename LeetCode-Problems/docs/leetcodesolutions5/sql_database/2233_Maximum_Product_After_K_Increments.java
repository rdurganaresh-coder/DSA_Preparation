import util.*;

class Solution2233_Maximum_Product_After_K_Increments {
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : nums) {
            pq.offer(x);
        }
        while (k-- > 0) {
            pq.offer(pq.poll() + 1);
        }
        final int mod = (int) 1e9 + 7;
        long ans = 1;
        for (int x : pq) {
            ans = (ans * x) % mod;
        }
        return (int) ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2233_Maximum_Product_After_K_Increments _tcSol = new Solution2233_Maximum_Product_After_K_Increments();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,4], k = 5");
        try {
            int[] nums = new int[]{0, 4};
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumProduct(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [6,3,3,2], k = 2");
        try {
            int[] nums = new int[]{6, 3, 3, 2};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumProduct(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "216");
        System.out.println();
    }
}
