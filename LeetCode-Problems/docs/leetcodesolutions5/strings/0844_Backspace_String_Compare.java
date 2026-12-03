import util.*;

class Solution0844_Backspace_String_Compare {
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1, j = t.length() - 1;
        int skip1 = 0, skip2 = 0;
        for (; i >= 0 || j >= 0; --i, --j) {
            while (i >= 0) {
                if (s.charAt(i) == '#') {
                    ++skip1;
                    --i;
                } else if (skip1 > 0) {
                    --skip1;
                    --i;
                } else {
                    break;
                }
            }
            while (j >= 0) {
                if (t.charAt(j) == '#') {
                    ++skip2;
                    --j;
                } else if (skip2 > 0) {
                    --skip2;
                    --j;
                } else {
                    break;
                }
            }
            if (i >= 0 && j >= 0) {
                if (s.charAt(i) != t.charAt(j)) {
                    return false;
                }
            } else if (i >= 0 || j >= 0) {
                return false;
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0844_Backspace_String_Compare _tcSol = new Solution0844_Backspace_String_Compare();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"ab#c\", t = \"ad#c\"");
        try {
            String s = "ab#c";
            String t = "ad#c";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.backspaceCompare(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"ab##\", t = \"c#d#\"");
        try {
            String s = "ab##";
            String t = "c#d#";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.backspaceCompare(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"a#c\", t = \"b\"");
        try {
            String s = "a#c";
            String t = "b";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.backspaceCompare(s, t)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}