import util.*;

class Solution2599_Make_the_Prefix_Sum_Non_negative {
    public int makePrefSumNonNegative(int[] nums) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int ans = 0;
        long s = 0;
        for (int x : nums) {
            s += x;
            if (x < 0) {
                pq.offer(x);
            }
            while (s < 0) {
                s -= pq.poll();
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2599_Make_the_Prefix_Sum_Non_negative _tcSol = new Solution2599_Make_the_Prefix_Sum_Non_negative();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,3,-5,4]");
        try {
            int[] nums = new int[]{2, 3, -5, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.makePrefSumNonNegative(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,-5,-2,6]");
        try {
            int[] nums = new int[]{3, -5, -2, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.makePrefSumNonNegative(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}