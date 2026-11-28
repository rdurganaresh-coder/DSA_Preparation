package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2351_First_Letter_to_Appear_Twice {
    public char repeatedCharacter(String s) {
        int[] cnt = new int[26];
        for (int i = 0;; ++i) {
            char c = s.charAt(i);
            if (++cnt[c - 'a'] == 2) {
                return c;
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2351_First_Letter_to_Appear_Twice _tcSol = new Solution2351_First_Letter_to_Appear_Twice();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abccbaacz\"");
        try {
            String s = "abccbaacz";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.repeatedCharacter(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"c\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcdd\"");
        try {
            String s = "abcdd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.repeatedCharacter(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"d\"");
        System.out.println();
    }
}