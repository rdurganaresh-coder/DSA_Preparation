package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1256_Encode_Number {
    public String encode(int num) {
        return Integer.toBinaryString(num + 1).substring(1);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1256_Encode_Number _tcSol = new Solution1256_Encode_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 23");
        try {
            int num = 23;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.encode(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"1000\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 107");
        try {
            int num = 107;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.encode(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"101100\"");
        System.out.println();
    }
}