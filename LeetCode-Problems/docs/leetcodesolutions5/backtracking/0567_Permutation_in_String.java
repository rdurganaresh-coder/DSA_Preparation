import util.*;

class Solution0567_Permutation_in_String {
    public boolean checkInclusion(String s1, String s2) {
        int need = 0;
        int[] cnt = new int[26];
        for (char c : s1.toCharArray()) {
            if (++cnt[c - 'a'] == 1) {
                ++need;
            }
        }
        int m = s1.length(), n = s2.length();
        for (int i = 0; i < n; ++i) {
            int c = s2.charAt(i) - 'a';
            if (--cnt[c] == 0) {
                --need;
            }
            if (i >= m) {
                c = s2.charAt(i - m) - 'a';
                if (++cnt[c] == 1) {
                    ++need;
                }
            }
            if (need == 0) {
                return true;
            }
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0567_Permutation_in_String _tcSol = new Solution0567_Permutation_in_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s1 = \"ab\", s2 = \"eidbaooo\"");
        try {
            String s1 = "ab";
            String s2 = "eidbaooo";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkInclusion(s1, s2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s1 = \"ab\", s2 = \"eidboaoo\"");
        try {
            String s1 = "ab";
            String s2 = "eidboaoo";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.checkInclusion(s1, s2)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
