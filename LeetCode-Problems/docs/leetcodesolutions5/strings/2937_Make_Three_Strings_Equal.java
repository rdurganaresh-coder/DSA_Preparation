import util.*;

class Solution2937_Make_Three_Strings_Equal {
    public int findMinimumOperations(String s1, String s2, String s3) {
        int s = s1.length() + s2.length() + s3.length();
        int n = Math.min(Math.min(s1.length(), s2.length()), s3.length());
        for (int i = 0; i < n; ++i) {
            if (!(s1.charAt(i) == s2.charAt(i) && s2.charAt(i) == s3.charAt(i))) {
                return i == 0 ? -1 : s - 3 * i;
            }
        }
        return s - 3 * n;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2937_Make_Three_Strings_Equal _tcSol = new Solution2937_Make_Three_Strings_Equal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s1 = \"abc\", s2 = \"abb\", s3 = \"ab\"");
        try {
            String s1 = "abc";
            String s2 = "abb";
            String s3 = "ab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinimumOperations(s1, s2, s3)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s1 = \"dac\", s2 = \"bac\", s3 = \"cac\"");
        try {
            String s1 = "dac";
            String s2 = "bac";
            String s3 = "cac";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMinimumOperations(s1, s2, s3)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}