package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2525_Categorize_Box_According_to_Criteria_2 {
    public String categorizeBox(int length, int width, int height, int mass) {
        long v = (long) length * width * height;
        boolean bulky = length >= 1e4 || width >= 1e4 || height >= 1e4 || v >= 1e9;
        boolean heavy = mass >= 100;

        if (bulky && heavy) {
            return "Both";
        }
        if (bulky) {
            return "Bulky";
        }
        if (heavy) {
            return "Heavy";
        }

        return "Neither";
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2525_Categorize_Box_According_to_Criteria_2 _tcSol = new Solution2525_Categorize_Box_According_to_Criteria_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "length = 1000, width = 35, height = 700, mass = 300");
        try {
            int length = 1000;
            int width = 35;
            int height = 700;
            int mass = 300;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.categorizeBox(length, width, height, mass)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Heavy\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "length = 200, width = 50, height = 800, mass = 50");
        try {
            int length = 200;
            int width = 50;
            int height = 800;
            int mass = 50;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.categorizeBox(length, width, height, mass)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Neither\"");
        System.out.println();
    }
}