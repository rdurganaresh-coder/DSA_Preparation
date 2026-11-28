package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0383_Ransom_Note {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] cnt = new int[26];
        for (int i = 0; i < magazine.length(); ++i) {
            ++cnt[magazine.charAt(i) - 'a'];
        }
        for (int i = 0; i < ransomNote.length(); ++i) {
            if (--cnt[ransomNote.charAt(i) - 'a'] < 0) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0383_Ransom_Note _tcSol = new Solution0383_Ransom_Note();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "ransomNote = \"a\", magazine = \"b\"");
        try {
            String ransomNote = "a";
            String magazine = "b";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canConstruct(ransomNote, magazine)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "ransomNote = \"aa\", magazine = \"ab\"");
        try {
            String ransomNote = "aa";
            String magazine = "ab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canConstruct(ransomNote, magazine)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "ransomNote = \"aa\", magazine = \"aab\"");
        try {
            String ransomNote = "aa";
            String magazine = "aab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canConstruct(ransomNote, magazine)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}