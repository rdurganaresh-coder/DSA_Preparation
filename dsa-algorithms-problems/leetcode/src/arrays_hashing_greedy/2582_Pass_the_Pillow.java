package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2582_Pass_the_Pillow {
    public int passThePillow(int n, int time) {
        int ans = 1, k = 1;
        while (time-- > 0) {
            ans += k;
            if (ans == 1 || ans == n) {
                k *= -1;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2582_Pass_the_Pillow _tcSol = new Solution2582_Pass_the_Pillow();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 4, time = 5");
        try {
            int n = 4;
            int time = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.passThePillow(n, time)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 3, time = 2");
        try {
            int n = 3;
            int time = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.passThePillow(n, time)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}