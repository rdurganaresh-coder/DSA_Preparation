package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.*;

class Solution2856_Minimum_Array_Length_After_Pair_Removals {
    public int minLengthAfterRemovals(List<Integer> nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for (int x : cnt.values()) {
            pq.offer(x);
        }
        int ans = nums.size();
        while (pq.size() > 1) {
            int x = pq.poll();
            int y = pq.poll();
            x--;
            y--;
            if (x > 0) {
                pq.offer(x);
            }
            if (y > 0) {
                pq.offer(y);
            }
            ans -= 2;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2856_Minimum_Array_Length_After_Pair_Removals _tcSol = new Solution2856_Minimum_Array_Length_After_Pair_Removals();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,4]");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 2, 3, 4);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minLengthAfterRemovals(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1,2,2,3,3]");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 1, 2, 2, 3, 3);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minLengthAfterRemovals(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1000000000,1000000000]");
        try {
            List<Integer> nums = LeetCodeUtils.list(1000000000, 1000000000);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minLengthAfterRemovals(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 4");
        System.out.println("  Input   : " + "nums = [2,3,4,4,4]");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 3, 4, 4, 4);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minLengthAfterRemovals(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}