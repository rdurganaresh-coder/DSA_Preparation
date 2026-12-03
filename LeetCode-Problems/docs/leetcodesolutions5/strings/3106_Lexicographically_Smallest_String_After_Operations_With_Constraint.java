import util.*;

class Solution3106_Lexicographically_Smallest_String_After_Operations_With_Constraint {
    public String getSmallestString(String s, int k) {
        char[] cs = s.toCharArray();
        for (int i = 0; i < cs.length; ++i) {
            char c1 = cs[i];
            for (char c2 = 'a'; c2 < c1; ++c2) {
                int d = Math.min(c1 - c2, 26 - c1 + c2);
                if (d <= k) {
                    cs[i] = c2;
                    k -= d;
                    break;
                }
            }
        }
        return new String(cs);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3106_Lexicographically_Smallest_String_After_Operations_With_Constraint _tcSol = new Solution3106_Lexicographically_Smallest_String_After_Operations_With_Constraint();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"zbbz\", k = 3");
        try {
            String s = "zbbz";
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getSmallestString(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"aaaz\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"xaxcd\", k = 4");
        try {
            String s = "xaxcd";
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getSmallestString(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"aawcd\"");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"lol\", k = 0");
        try {
            String s = "lol";
            int k = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getSmallestString(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"lol\"");
        System.out.println();
    }
}