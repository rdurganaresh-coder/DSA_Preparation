package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0517_Super_Washing_Machines {
    public int findMinMoves(int[] machines) {
        int n = machines.length;
        int s = 0;
        for (int x : machines) {
            s += x;
        }
        if (s % n != 0) {
            return -1;
        }
        int k = s / n;
        s = 0;
        int ans = 0;
        for (int x : machines) {
            x -= k;
            s += x;
            ans = Math.max(ans, Math.max(Math.abs(s), x));
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0517_Super_Washing_Machines _tcSol = new Solution0517_Super_Washing_Machines();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "machines = [1,0,5]");
        try {
            int[] machines = new int[]{1, 0, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinMoves(machines)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "machines = [0,3,0]");
        try {
            int[] machines = new int[]{0, 3, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinMoves(machines)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "machines = [0,2,0]");
        try {
            int[] machines = new int[]{0, 2, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinMoves(machines)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}