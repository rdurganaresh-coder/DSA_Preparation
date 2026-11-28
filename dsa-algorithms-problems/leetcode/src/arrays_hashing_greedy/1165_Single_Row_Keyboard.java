package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1165_Single_Row_Keyboard {
    public int calculateTime(String keyboard, String word) {
        int[] pos = new int[26];
        for (int i = 0; i < 26; ++i) {
            pos[keyboard.charAt(i) - 'a'] = i;
        }
        int ans = 0, i = 0;
        for (int k = 0; k < word.length(); ++k) {
            int j = pos[word.charAt(k) - 'a'];
            ans += Math.abs(i - j);
            i = j;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1165_Single_Row_Keyboard _tcSol = new Solution1165_Single_Row_Keyboard();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "keyboard = \"abcdefghijklmnopqrstuvwxyz\", word = \"cba\"");
        try {
            String keyboard = "abcdefghijklmnopqrstuvwxyz";
            String word = "cba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.calculateTime(keyboard, word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "keyboard = \"pqrstuvwxyzabcdefghijklmno\", word = \"leetcode\"");
        try {
            String keyboard = "pqrstuvwxyzabcdefghijklmno";
            String word = "leetcode";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.calculateTime(keyboard, word)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "73");
        System.out.println();
    }
}