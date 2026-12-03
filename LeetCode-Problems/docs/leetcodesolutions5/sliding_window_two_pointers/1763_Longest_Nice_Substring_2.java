import util.*;

class Solution1763_Longest_Nice_Substring_2 {
    public String longestNiceSubstring(String s) {
        int n = s.length();
        int k = -1;
        int mx = 0;
        for (int i = 0; i < n; ++i) {
            int lower = 0, upper = 0;
            for (int j = i; j < n; ++j) {
                char c = s.charAt(j);
                if (Character.isLowerCase(c)) {
                    lower |= 1 << (c - 'a');
                } else {
                    upper |= 1 << (c - 'A');
                }
                if (lower == upper && mx < j - i + 1) {
                    mx = j - i + 1;
                    k = i;
                }
            }
        }
        return k == -1 ? "" : s.substring(k, k + mx);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1763_Longest_Nice_Substring_2 _tcSol = new Solution1763_Longest_Nice_Substring_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"YazaAay\"");
        try {
            String s = "YazaAay";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestNiceSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"aAa\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"Bb\"");
        try {
            String s = "Bb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestNiceSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"Bb\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"c\"");
        try {
            String s = "c";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestNiceSubstring(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"\"");
        System.out.println();
    }
}