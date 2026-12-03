import util.*;

class Solution1844_Replace_All_Digits_with_Characters {
    public String replaceDigits(String s) {
        char[] cs = s.toCharArray();
        for (int i = 1; i < cs.length; i += 2) {
            cs[i] = (char) (cs[i - 1] + (cs[i] - '0'));
        }
        return String.valueOf(cs);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1844_Replace_All_Digits_with_Characters _tcSol = new Solution1844_Replace_All_Digits_with_Characters();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"a1c1e1\"");
        try {
            String s = "a1c1e1";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.replaceDigits(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abcdef\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"a1b2c3d4e\"");
        try {
            String s = "a1b2c3d4e";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.replaceDigits(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"abbdcfdhe\"");
        System.out.println();
    }
}