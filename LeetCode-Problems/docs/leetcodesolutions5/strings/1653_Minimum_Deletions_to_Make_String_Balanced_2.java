import util.*;

class Solution1653_Minimum_Deletions_to_Make_String_Balanced_2 {
    public int minimumDeletions(String s) {
        int lb = 0, ra = 0;
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == 'a') {
                ++ra;
            }
        }
        int ans = n;
        for (int i = 0; i < n; ++i) {
            ra -= (s.charAt(i) == 'a' ? 1 : 0);
            ans = Math.min(ans, lb + ra);
            lb += (s.charAt(i) == 'b' ? 1 : 0);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1653_Minimum_Deletions_to_Make_String_Balanced_2 _tcSol = new Solution1653_Minimum_Deletions_to_Make_String_Balanced_2();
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