import util.*;

class Solution3517_Smallest_Palindromic_Rearrangement_I {
    public String smallestPalindrome(String s) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            cnt[c - 'a']++;
        }

        StringBuilder t = new StringBuilder();
        String ch = "";

        for (char c = 'a'; c <= 'z'; c++) {
            int idx = c - 'a';
            int v = cnt[idx] / 2;
            if (v > 0) {
                t.append(String.valueOf(c).repeat(v));
            }
            cnt[idx] -= v * 2;
            if (cnt[idx] == 1) {
                ch = String.valueOf(c);
            }
        }

        String ans = t.toString();
        ans = ans + ch + new StringBuilder(ans).reverse();
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3517_Smallest_Palindromic_Rearrangement_I _tcSol = new Solution3517_Smallest_Palindromic_Rearrangement_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"z\"");
        try {
            String s = "z";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestPalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"z\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"babab\"");
        try {
            String s = "babab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestPalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abbba\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"daccad\"");
        try {
            String s = "daccad";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestPalindrome(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"acddca\"");
        System.out.println();
    }
}
