package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1629_Slowest_Key {
    public char slowestKey(int[] releaseTimes, String keysPressed) {
        char ans = keysPressed.charAt(0);
        int mx = releaseTimes[0];
        for (int i = 1; i < releaseTimes.length; ++i) {
            int d = releaseTimes[i] - releaseTimes[i - 1];
            if (d > mx || (d == mx && keysPressed.charAt(i) > ans)) {
                mx = d;
                ans = keysPressed.charAt(i);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1629_Slowest_Key _tcSol = new Solution1629_Slowest_Key();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "releaseTimes = [9,29,49,50], keysPressed = \"cbcd\"");
        try {
            int[] releaseTimes = new int[]{9, 29, 49, 50};
            String keysPressed = "cbcd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.slowestKey(releaseTimes, keysPressed)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"c\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "releaseTimes = [12,23,36,46,62], keysPressed = \"spuda\"");
        try {
            int[] releaseTimes = new int[]{12, 23, 36, 46, 62};
            String keysPressed = "spuda";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.slowestKey(releaseTimes, keysPressed)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"a\"");
        System.out.println();
    }
}