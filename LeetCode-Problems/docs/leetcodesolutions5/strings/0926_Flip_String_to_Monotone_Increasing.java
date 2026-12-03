import util.*;

class Solution0926_Flip_String_to_Monotone_Increasing {
    public int minFlipsMonoIncr(String s) {
        int n = s.length();
        int tot = 0;
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '0') {
                ++tot;
            }
        }
        int ans = tot, cur = 0;
        for (int i = 1; i <= n; ++i) {
            if (s.charAt(i - 1) == '0') {
                ++cur;
            }
            ans = Math.min(ans, i - cur + tot - cur);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0926_Flip_String_to_Monotone_Increasing _tcSol = new Solution0926_Flip_String_to_Monotone_Increasing();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"00110\"");
        try {
            String s = "00110";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minFlipsMonoIncr(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"010110\"");
        try {
            String s = "010110";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minFlipsMonoIncr(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"00011000\"");
        try {
            String s = "00011000";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minFlipsMonoIncr(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}