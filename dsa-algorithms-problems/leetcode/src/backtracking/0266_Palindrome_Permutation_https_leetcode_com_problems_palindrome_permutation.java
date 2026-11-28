package backtracking;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;


import java.util.Arrays;class PalindromePermutationHttpsLeetcodeComProblemsPalindromePermutation {
    public boolean canPermutePalindrome(String s) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            ++cnt[c - 'a'];
        }
        int odd = 0;
        for (int x : cnt) {
            odd += x & 1;
        }
        return odd < 2;
    }

    // ===== Generated test cases (from the problem examples) =====
    private static String _tcShow(Object o) {
        String s = java.util.Arrays.deepToString(new Object[] {o});
        return s.substring(1, s.length() - 1);
    }

    public static void main(String[] args) {
        PalindromePermutationHttpsLeetcodeComProblemsPalindromePermutation _tcSol = new PalindromePermutationHttpsLeetcodeComProblemsPalindromePermutation();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"code\"");
        try {
            String s = "code";
            System.out.println("  Output  : " + _tcShow(_tcSol.canPermutePalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"aab\"");
        try {
            String s = "aab";
            System.out.println("  Output  : " + _tcShow(_tcSol.canPermutePalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"carerac\"");
        try {
            String s = "carerac";
            System.out.println("  Output  : " + _tcShow(_tcSol.canPermutePalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}