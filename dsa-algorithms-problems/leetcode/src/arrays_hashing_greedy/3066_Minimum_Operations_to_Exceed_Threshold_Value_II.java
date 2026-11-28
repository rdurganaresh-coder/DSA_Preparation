package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3066_Minimum_Operations_to_Exceed_Threshold_Value_II {
    public int minOperations(int[] nums, int k) {
        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (int x : nums) {
            pq.offer((long) x);
        }
        int ans = 0;
        for (; pq.size() > 1 && pq.peek() < k; ++ans) {
            long x = pq.poll(), y = pq.poll();
            pq.offer(x * 2 + y);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3066_Minimum_Operations_to_Exceed_Threshold_Value_II _tcSol = new Solution3066_Minimum_Operations_to_Exceed_Threshold_Value_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,11,10,1,3], k = 10");
        try {
            int[] nums = new int[]{2, 11, 10, 1, 3};
            int k = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1,2,4,9], k = 20");
        try {
            int[] nums = new int[]{1, 1, 2, 4, 9};
            int k = 20;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}
