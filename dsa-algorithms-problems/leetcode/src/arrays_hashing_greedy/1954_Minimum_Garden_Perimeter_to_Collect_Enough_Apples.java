package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1954_Minimum_Garden_Perimeter_to_Collect_Enough_Apples {
    public long minimumPerimeter(long neededApples) {
        long x = 1;
        while (2 * x * (x + 1) * (2 * x + 1) < neededApples) {
            ++x;
        }
        return 8 * x;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1954_Minimum_Garden_Perimeter_to_Collect_Enough_Apples _tcSol = new Solution1954_Minimum_Garden_Perimeter_to_Collect_Enough_Apples();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "neededApples = 1");
        try {
            long neededApples = 1L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumPerimeter(neededApples)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "neededApples = 13");
        try {
            long neededApples = 13L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumPerimeter(neededApples)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "16");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "neededApples = 1000000000");
        try {
            long neededApples = 1000000000L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumPerimeter(neededApples)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5040");
        System.out.println();
    }
}