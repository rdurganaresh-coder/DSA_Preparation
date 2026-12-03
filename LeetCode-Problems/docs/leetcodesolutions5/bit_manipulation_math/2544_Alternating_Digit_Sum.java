import util.*;

class Solution2544_Alternating_Digit_Sum {
    public int alternateDigitSum(int n) {
        int ans = 0, sign = 1;
        for (char c : String.valueOf(n).toCharArray()) {
            int x = c - '0';
            ans += sign * x;
            sign *= -1;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2544_Alternating_Digit_Sum _tcSol = new Solution2544_Alternating_Digit_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 521");
        try {
            int n = 521;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.alternateDigitSum(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 111");
        try {
            int n = 111;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.alternateDigitSum(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 886996");
        try {
            int n = 886996;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.alternateDigitSum(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}