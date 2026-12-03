import util.*;

class Solution3461_Check_If_Digits_Are_Equal_in_String_After_Operations_I {
    public boolean hasSameDigits(String s) {
        char[] t = s.toCharArray();
        int n = t.length;
        for (int k = n - 1; k > 1; --k) {
            for (int i = 0; i < k; ++i) {
                t[i] = (char) ((t[i] - '0' + t[i + 1] - '0') % 10 + '0');
            }
        }
        return t[0] == t[1];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3461_Check_If_Digits_Are_Equal_in_String_After_Operations_I _tcSol = new Solution3461_Check_If_Digits_Are_Equal_in_String_After_Operations_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"3902\"");
        try {
            String s = "3902";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasSameDigits(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"34789\"");
        try {
            String s = "34789";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hasSameDigits(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
