package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2833_Furthest_Point_From_Origin {
    public int furthestDistanceFromOrigin(String moves) {
        return Math.abs(count(moves, 'L') - count(moves, 'R')) + count(moves, '_');
    }

    private int count(String s, char c) {
        int cnt = 0;
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == c) {
                ++cnt;
            }
        }
        return cnt;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2833_Furthest_Point_From_Origin _tcSol = new Solution2833_Furthest_Point_From_Origin();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "moves = \"L_RL__R\"");
        try {
            String moves = "L_RL__R";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.furthestDistanceFromOrigin(moves)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "moves = \"_R__LL_\"");
        try {
            String moves = "_R__LL_";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.furthestDistanceFromOrigin(moves)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "moves = \"_______\"");
        try {
            String moves = "_______";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.furthestDistanceFromOrigin(moves)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}