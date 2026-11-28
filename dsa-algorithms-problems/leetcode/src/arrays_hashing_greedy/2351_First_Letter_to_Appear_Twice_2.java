package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2351_First_Letter_to_Appear_Twice_2 {
    public char repeatedCharacter(String s) {
        int mask = 0;
        for (int i = 0;; ++i) {
            char c = s.charAt(i);
            if ((mask >> (c - 'a') & 1) == 1) {
                return c;
            }
            mask |= 1 << (c - 'a');
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2351_First_Letter_to_Appear_Twice_2 _tcSol = new Solution2351_First_Letter_to_Appear_Twice_2();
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