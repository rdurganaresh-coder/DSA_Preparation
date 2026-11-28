package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

class Solution3571_Find_the_Shortest_Superstring_II {
    public String shortestSuperstring(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        if (m > n) {
            return shortestSuperstring(s2, s1);
        }
        if (s2.contains(s1)) {
            return s2;
        }
        for (int i = 0; i < m; i++) {
            if (s2.startsWith(s1.substring(i))) {
                return s1.substring(0, i) + s2;
            }
            if (s2.endsWith(s1.substring(0, m - i))) {
                return s2 + s1.substring(m - i);
            }
        }
        return s1 + s2;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3571_Find_the_Shortest_Superstring_II _tcSol = new Solution3571_Find_the_Shortest_Superstring_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s1 = \"aba\", s2 = \"bab\"");
        try {
            String s1 = "aba";
            String s2 = "bab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.shortestSuperstring(s1, s2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abab\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s1 = \"aa\", s2 = \"aaa\"");
        try {
            String s1 = "aa";
            String s2 = "aaa";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.shortestSuperstring(s1, s2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"aaa\"");
        System.out.println();
    }
}
