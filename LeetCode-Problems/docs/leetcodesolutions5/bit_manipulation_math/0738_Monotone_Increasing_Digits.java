import util.*;

class Solution0738_Monotone_Increasing_Digits {
    public int monotoneIncreasingDigits(int n) {
        char[] s = String.valueOf(n).toCharArray();
        int i = 1;
        for (; i < s.length && s[i - 1] <= s[i]; ++i)
            ;
        if (i < s.length) {
            for (; i > 0 && s[i - 1] > s[i]; --i) {
                --s[i - 1];
            }
            ++i;
            for (; i < s.length; ++i) {
                s[i] = '9';
            }
        }
        return Integer.parseInt(String.valueOf(s));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0738_Monotone_Increasing_Digits _tcSol = new Solution0738_Monotone_Increasing_Digits();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 10");
        try {
            int n = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.monotoneIncreasingDigits(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 1234");
        try {
            int n = 1234;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.monotoneIncreasingDigits(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1234");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 332");
        try {
            int n = 332;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.monotoneIncreasingDigits(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "299");
        System.out.println();
    }
}