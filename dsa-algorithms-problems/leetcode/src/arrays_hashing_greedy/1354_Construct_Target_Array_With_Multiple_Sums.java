package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1354_Construct_Target_Array_With_Multiple_Sums {
    public boolean isPossible(int[] target) {
        PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
        long s = 0;
        for (int x : target) {
            s += x;
            pq.offer((long) x);
        }
        while (pq.peek() > 1) {
            long mx = pq.poll();
            long t = s - mx;
            if (t == 0 || mx - t < 1) {
                return false;
            }
            long x = mx % t;
            if (x == 0) {
                x = t;
            }
            pq.offer(x);
            s = s - mx + x;
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1354_Construct_Target_Array_With_Multiple_Sums _tcSol = new Solution1354_Construct_Target_Array_With_Multiple_Sums();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "target = [9,3,5]");
        try {
            int[] target = new int[]{9, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPossible(target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "target = [1,1,1,2]");
        try {
            int[] target = new int[]{1, 1, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPossible(target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "target = [8,5]");
        try {
            int[] target = new int[]{8, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPossible(target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}