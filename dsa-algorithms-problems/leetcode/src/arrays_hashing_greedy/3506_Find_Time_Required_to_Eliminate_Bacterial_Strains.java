package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3506_Find_Time_Required_to_Eliminate_Bacterial_Strains {
    public long minEliminationTime(int[] timeReq, int splitTime) {
        PriorityQueue<Long> q = new PriorityQueue<>();
        for (int x : timeReq) {
            q.offer((long) x);
        }
        while (q.size() > 1) {
            q.poll();
            q.offer(q.poll() + splitTime);
        }
        return q.poll();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3506_Find_Time_Required_to_Eliminate_Bacterial_Strains _tcSol = new Solution3506_Find_Time_Required_to_Eliminate_Bacterial_Strains();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "timeReq = [10,4,5], splitTime = 2");
        try {
            int[] timeReq = new int[]{10, 4, 5};
            int splitTime = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minEliminationTime(timeReq, splitTime)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "timeReq = [10,4], splitTime = 5");
        try {
            int[] timeReq = new int[]{10, 4};
            int splitTime = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minEliminationTime(timeReq, splitTime)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();
    }
}