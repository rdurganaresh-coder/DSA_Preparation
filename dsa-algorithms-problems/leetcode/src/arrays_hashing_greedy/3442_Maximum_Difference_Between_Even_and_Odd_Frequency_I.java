package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import util.LeetCodeUtils;


class Solution3442_Maximum_Difference_Between_Even_and_Odd_Frequency_I {
    public int maxDifference(String s) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            ++cnt[c - 'a'];
        }
        int a = 0, b = 1 << 30;
        for (int v : cnt) {
            if (v % 2 == 1) {
                a = Math.max(a, v);
            } else if (v > 0) {
                b = Math.min(b, v);
            }
        }
        return a - b;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3442_Maximum_Difference_Between_Even_and_Odd_Frequency_I _tcSol = new Solution3442_Maximum_Difference_Between_Even_and_Odd_Frequency_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aaaaabbc\"");
        try {
            String s = "aaaaabbc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxDifference(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcabcab\"");
        try {
            String s = "abcabcab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxDifference(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
