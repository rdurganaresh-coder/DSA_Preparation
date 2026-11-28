package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2386_Find_the_K_Sum_of_an_Array {
    public long kSum(int[] nums, int k) {
        long mx = 0;
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            if (nums[i] > 0) {
                mx += nums[i];
            } else {
                nums[i] *= -1;
            }
        }
        Arrays.sort(nums);
        PriorityQueue<Pair<Long, Integer>> pq
            = new PriorityQueue<>(Comparator.comparing(Pair::getKey));
        pq.offer(new Pair<>(0L, 0));
        while (--k > 0) {
            var p = pq.poll();
            long s = p.getKey();
            int i = p.getValue();
            if (i < n) {
                pq.offer(new Pair<>(s + nums[i], i + 1));
                if (i > 0) {
                    pq.offer(new Pair<>(s + nums[i] - nums[i - 1], i + 1));
                }
            }
        }
        return mx - pq.peek().getKey();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2386_Find_the_K_Sum_of_an_Array _tcSol = new Solution2386_Find_the_K_Sum_of_an_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,4,-2], k = 5");
        try {
            int[] nums = new int[]{2, 4, -2};
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kSum(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,-2,3,4,-10,12], k = 16");
        try {
            int[] nums = new int[]{1, -2, 3, 4, -10, 12};
            int k = 16;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.kSum(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();
    }
}