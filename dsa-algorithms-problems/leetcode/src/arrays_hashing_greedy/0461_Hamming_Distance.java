package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0461_Hamming_Distance {
    public int hammingDistance(int x, int y) {
        return Integer.bitCount(x ^ y);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0461_Hamming_Distance _tcSol = new Solution0461_Hamming_Distance();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "x = 1, y = 4");
        try {
            int x = 1;
            int y = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hammingDistance(x, y)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "x = 3, y = 1");
        try {
            int x = 3;
            int y = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hammingDistance(x, y)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}