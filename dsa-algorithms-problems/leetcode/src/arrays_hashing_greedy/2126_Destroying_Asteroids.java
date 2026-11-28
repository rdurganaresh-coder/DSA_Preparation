package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2126_Destroying_Asteroids {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        Arrays.sort(asteroids);
        long m = mass;
        for (int x : asteroids) {
            if (m < x) {
                return false;
            }
            m += x;
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2126_Destroying_Asteroids _tcSol = new Solution2126_Destroying_Asteroids();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "mass = 10, asteroids = [3,9,19,5,21]");
        try {
            int mass = 10;
            int[] asteroids = new int[]{3, 9, 19, 5, 21};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.asteroidsDestroyed(mass, asteroids)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "mass = 5, asteroids = [4,9,23,4]");
        try {
            int mass = 5;
            int[] asteroids = new int[]{4, 9, 23, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.asteroidsDestroyed(mass, asteroids)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
