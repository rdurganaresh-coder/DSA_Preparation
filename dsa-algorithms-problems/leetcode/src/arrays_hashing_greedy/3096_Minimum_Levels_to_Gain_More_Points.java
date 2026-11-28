package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3096_Minimum_Levels_to_Gain_More_Points {
    public int minimumLevels(int[] possible) {
        int s = 0;
        for (int x : possible) {
            s += x == 0 ? -1 : 1;
        }
        int t = 0;
        for (int i = 1; i < possible.length; ++i) {
            t += possible[i - 1] == 0 ? -1 : 1;
            if (t > s - t) {
                return i;
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3096_Minimum_Levels_to_Gain_More_Points _tcSol = new Solution3096_Minimum_Levels_to_Gain_More_Points();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "possible = [1,0,1,0]");
        try {
            int[] possible = new int[]{1, 0, 1, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumLevels(possible)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "possible = [1,1,1,1,1]");
        try {
            int[] possible = new int[]{1, 1, 1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumLevels(possible)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "possible = [0,0]");
        try {
            int[] possible = new int[]{0, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumLevels(possible)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}