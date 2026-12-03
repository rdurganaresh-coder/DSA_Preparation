import util.*;

class Solution1796_Second_Largest_Digit_in_a_String_2 {
    public int secondHighest(String s) {
        int mask = 0;
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                mask |= 1 << (c - '0');
            }
        }
        for (int i = 9, cnt = 0; i >= 0; --i) {
            if (((mask >> i) & 1) == 1 && ++cnt == 2) {
                return i;
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1796_Second_Largest_Digit_in_a_String_2 _tcSol = new Solution1796_Second_Largest_Digit_in_a_String_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"dfa12321afd\"");
        try {
            String s = "dfa12321afd";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.secondHighest(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"abc1111\"");
        try {
            String s = "abc1111";
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.secondHighest(s)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}