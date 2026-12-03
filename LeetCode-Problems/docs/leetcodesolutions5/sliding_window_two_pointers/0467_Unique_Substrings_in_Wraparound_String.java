import util.*;

class Solution0467_Unique_Substrings_in_Wraparound_String {
    public int findSubstringInWraproundString(String s) {
        int[] f = new int[26];
        int n = s.length();
        for (int i = 0, k = 0; i < n; ++i) {
            if (i > 0 && (s.charAt(i) - s.charAt(i - 1) + 26) % 26 == 1) {
                ++k;
            } else {
                k = 1;
            }
            f[s.charAt(i) - 'a'] = Math.max(f[s.charAt(i) - 'a'], k);
        }
        return Arrays.stream(f).sum();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0467_Unique_Substrings_in_Wraparound_String _tcSol = new Solution0467_Unique_Substrings_in_Wraparound_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"a\"");
        try {
            String s = "a";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSubstringInWraproundString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"cac\"");
        try {
            String s = "cac";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSubstringInWraproundString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"zab\"");
        try {
            String s = "zab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSubstringInWraproundString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();
    }
}