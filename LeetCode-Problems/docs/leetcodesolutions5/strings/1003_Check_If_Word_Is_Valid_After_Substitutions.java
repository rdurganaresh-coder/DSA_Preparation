import util.*;

class Solution1003_Check_If_Word_Is_Valid_After_Substitutions {
    public boolean isValid(String s) {
        if (s.length() % 3 > 0) {
            return false;
        }
        StringBuilder t = new StringBuilder();
        for (char c : s.toCharArray()) {
            t.append(c);
            if (t.length() >= 3 && "abc".equals(t.substring(t.length() - 3))) {
                t.delete(t.length() - 3, t.length());
            }
        }
        return t.isEmpty();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1003_Check_If_Word_Is_Valid_After_Substitutions _tcSol = new Solution1003_Check_If_Word_Is_Valid_After_Substitutions();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"aabcbc\"");
        try {
            String s = "aabcbc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValid(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abcabcababcc\"");
        try {
            String s = "abcabcababcc";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValid(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"abccba\"");
        try {
            String s = "abccba";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isValid(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}