import util.*;

class Solution3340_Check_Balanced_String {
    public boolean isBalanced(String num) {
        int[] f = new int[2];
        for (int i = 0; i < num.length(); ++i) {
            f[i & 1] += num.charAt(i) - '0';
        }
        return f[0] == f[1];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3340_Check_Balanced_String _tcSol = new Solution3340_Check_Balanced_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = \"1234\"");
        try {
            String num = "1234";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isBalanced(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = \"24123\"");
        try {
            String num = "24123";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isBalanced(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();
    }
}
