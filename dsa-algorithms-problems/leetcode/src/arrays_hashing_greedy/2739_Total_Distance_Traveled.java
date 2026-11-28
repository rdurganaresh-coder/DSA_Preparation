package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2739_Total_Distance_Traveled {
    public int distanceTraveled(int mainTank, int additionalTank) {
        int ans = 0, cur = 0;
        while (mainTank > 0) {
            cur++;
            ans += 10;
            mainTank--;
            if (cur % 5 == 0 && additionalTank > 0) {
                additionalTank--;
                mainTank++;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2739_Total_Distance_Traveled _tcSol = new Solution2739_Total_Distance_Traveled();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "mainTank = 5, additionalTank = 10");
        try {
            int mainTank = 5;
            int additionalTank = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distanceTraveled(mainTank, additionalTank)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "60");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "mainTank = 1, additionalTank = 2");
        try {
            int mainTank = 1;
            int additionalTank = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distanceTraveled(mainTank, additionalTank)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();
    }
}