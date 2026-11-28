package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3092_Most_Frequent_IDs {
    public long[] mostFrequentIDs(int[] nums, int[] freq) {
        Map<Integer, Long> cnt = new HashMap<>();
        Map<Long, Integer> lazy = new HashMap<>();
        int n = nums.length;
        long[] ans = new long[n];
        PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < n; ++i) {
            int x = nums[i], f = freq[i];
            lazy.merge(cnt.getOrDefault(x, 0L), 1, Integer::sum);
            cnt.merge(x, (long) f, Long::sum);
            pq.add(cnt.get(x));
            while (!pq.isEmpty() && lazy.getOrDefault(pq.peek(), 0) > 0) {
                lazy.merge(pq.poll(), -1, Integer::sum);
            }
            ans[i] = pq.isEmpty() ? 0 : pq.peek();
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3092_Most_Frequent_IDs _tcSol = new Solution3092_Most_Frequent_IDs();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,3,2,1], freq = [3,2,-3,1]");
        try {
            int[] nums = new int[]{2, 3, 2, 1};
            int[] freq = new int[]{3, 2, -3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mostFrequentIDs(nums, freq)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[3,3,2,2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5,5,3], freq = [2,-2,1]");
        try {
            int[] nums = new int[]{5, 5, 3};
            int[] freq = new int[]{2, -2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mostFrequentIDs(nums, freq)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,0,1]");
        System.out.println();
    }
}