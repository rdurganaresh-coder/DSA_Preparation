import util.*;

class Solution1221_Split_a_String_in_Balanced_Strings {
    public int balancedStringSplit(String s) {
        int ans = 0, l = 0;
        for (char c : s.toCharArray()) {
            if (c == 'L') {
                ++l;
            } else {
                --l;
            }
            if (l == 0) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1221_Split_a_String_in_Balanced_Strings _tcSol = new Solution1221_Split_a_String_in_Balanced_Strings();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"RLRRLLRLRL\"");
        try {
            String s = "RLRRLLRLRL";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.balancedStringSplit(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"RLRRRLLRLL\"");
        try {
            String s = "RLRRRLLRLL";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.balancedStringSplit(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "s = \"LLLLRRRR\"");
        try {
            String s = "LLLLRRRR";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.balancedStringSplit(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}