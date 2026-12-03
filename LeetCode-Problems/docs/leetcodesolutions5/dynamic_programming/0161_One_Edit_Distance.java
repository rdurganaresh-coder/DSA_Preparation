import util.*;

class Solution0161_One_Edit_Distance {
    public boolean isOneEditDistance(String s, String t) {
        int m = s.length(), n = t.length();
        if (m < n) {
            return isOneEditDistance(t, s);
        }
        if (m - n > 1) {
            return false;
        }
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) != t.charAt(i)) {
                if (m == n) {
                    return s.substring(i + 1).equals(t.substring(i + 1));
                }
                return s.substring(i + 1).equals(t.substring(i));
            }
        }
        return m == n + 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0161_One_Edit_Distance _tcSol = new Solution0161_One_Edit_Distance();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"ab\", t = \"acb\"");
        try {
            String s = "ab";
            String t = "acb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isOneEditDistance(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"\", t = \"\"");
        try {
            String s = "";
            String t = "";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isOneEditDistance(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}