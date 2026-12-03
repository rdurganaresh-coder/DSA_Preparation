import util.*;

class Solution1653_Minimum_Deletions_to_Make_String_Balanced {
    public int minimumDeletions(String s) {
        int n = s.length();
        int[] f = new int[n + 1];
        int b = 0;
        for (int i = 1; i <= n; ++i) {
            if (s.charAt(i - 1) == 'b') {
                f[i] = f[i - 1];
                ++b;
            } else {
                f[i] = Math.min(f[i - 1] + 1, b);
            }
        }
        return f[n];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1653_Minimum_Deletions_to_Make_String_Balanced _tcSol = new Solution1653_Minimum_Deletions_to_Make_String_Balanced();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aababbab\"");
        try {
            String s = "aababbab";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumDeletions(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"bbaaaaabb\"");
        try {
            String s = "bbaaaaabb";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumDeletions(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}