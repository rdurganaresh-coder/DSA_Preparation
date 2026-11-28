package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1953_Maximum_Number_of_Weeks_for_Which_You_Can_Work {
    public long numberOfWeeks(int[] milestones) {
        int mx = 0;
        long s = 0;
        for (int e : milestones) {
            s += e;
            mx = Math.max(mx, e);
        }
        long rest = s - mx;
        return mx > rest + 1 ? rest * 2 + 1 : s;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1953_Maximum_Number_of_Weeks_for_Which_You_Can_Work _tcSol = new Solution1953_Maximum_Number_of_Weeks_for_Which_You_Can_Work();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "milestones = [1,2,3]");
        try {
            int[] milestones = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfWeeks(milestones)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "milestones = [5,2,1]");
        try {
            int[] milestones = new int[]{5, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfWeeks(milestones)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}