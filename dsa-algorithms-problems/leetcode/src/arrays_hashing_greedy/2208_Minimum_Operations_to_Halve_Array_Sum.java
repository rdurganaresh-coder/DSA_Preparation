package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2208_Minimum_Operations_to_Halve_Array_Sum {
    public int halveArray(int[] nums) {
        PriorityQueue<Double> pq = new PriorityQueue<>(Collections.reverseOrder());
        double s = 0;
        for (int x : nums) {
            s += x;
            pq.offer((double) x);
        }
        s /= 2.0;
        int ans = 0;
        while (s > 0) {
            double t = pq.poll() / 2.0;
            s -= t;
            pq.offer(t);
            ++ans;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2208_Minimum_Operations_to_Halve_Array_Sum _tcSol = new Solution2208_Minimum_Operations_to_Halve_Array_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,19,8,1]");
        try {
            int[] nums = new int[]{5, 19, 8, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.halveArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,8,20]");
        try {
            int[] nums = new int[]{3, 8, 20};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.halveArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
