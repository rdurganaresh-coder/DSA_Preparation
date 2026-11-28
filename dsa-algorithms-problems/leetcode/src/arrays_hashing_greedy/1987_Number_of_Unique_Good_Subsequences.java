package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1987_Number_of_Unique_Good_Subsequences {
    public int numberOfUniqueGoodSubsequences(String binary) {
        final int mod = (int) 1e9 + 7;
        int f = 0, g = 0;
        int ans = 0;
        for (int i = 0; i < binary.length(); ++i) {
            if (binary.charAt(i) == '0') {
                g = (g + f) % mod;
                ans = 1;
            } else {
                f = (f + g + 1) % mod;
            }
        }
        ans = (ans + f + g) % mod;
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1987_Number_of_Unique_Good_Subsequences _tcSol = new Solution1987_Number_of_Unique_Good_Subsequences();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "binary = \"001\"");
        try {
            String binary = "001";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfUniqueGoodSubsequences(binary)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "binary = \"11\"");
        try {
            String binary = "11";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfUniqueGoodSubsequences(binary)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "binary = \"101\"");
        try {
            String binary = "101";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.numberOfUniqueGoodSubsequences(binary)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}