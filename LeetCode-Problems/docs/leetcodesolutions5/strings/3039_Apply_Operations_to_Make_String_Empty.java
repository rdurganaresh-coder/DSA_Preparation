import util.*;

class Solution3039_Apply_Operations_to_Make_String_Empty {
    public String lastNonEmptyString(String s) {
        int[] cnt = new int[26];
        int[] last = new int[26];
        int n = s.length();
        int mx = 0;
        for (int i = 0; i < n; ++i) {
            int c = s.charAt(i) - 'a';
            mx = Math.max(mx, ++cnt[c]);
            last[c] = i;
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            int c = s.charAt(i) - 'a';
            if (cnt[c] == mx && last[c] == i) {
                ans.append(s.charAt(i));
            }
        }
        return ans.toString();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3039_Apply_Operations_to_Make_String_Empty _tcSol = new Solution3039_Apply_Operations_to_Make_String_Empty();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aabcbbca\"");
        try {
            String s = "aabcbbca";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.lastNonEmptyString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"ba\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcd\"");
        try {
            String s = "abcd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.lastNonEmptyString(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abcd\"");
        System.out.println();
    }
}