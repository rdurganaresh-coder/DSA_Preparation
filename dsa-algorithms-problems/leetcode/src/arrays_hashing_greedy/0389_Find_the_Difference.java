package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0389_Find_the_Difference {
    public char findTheDifference(String s, String t) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); ++i) {
            ++cnt[s.charAt(i) - 'a'];
        }
        for (int i = 0;; ++i) {
            if (--cnt[t.charAt(i) - 'a'] < 0) {
                return t.charAt(i);
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0389_Find_the_Difference _tcSol = new Solution0389_Find_the_Difference();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"abcd\", t = \"abcde\"");
        try {
            String s = "abcd";
            String t = "abcde";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTheDifference(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"e\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"\", t = \"y\"");
        try {
            String s = "";
            String t = "y";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findTheDifference(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"y\"");
        System.out.println();
    }
}