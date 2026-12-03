import util.*;

class Solution2243_Calculate_Digit_Sum_of_a_String {
    public String digitSum(String s, int k) {
        while (s.length() > k) {
            int n = s.length();
            StringBuilder t = new StringBuilder();
            for (int i = 0; i < n; i += k) {
                int x = 0;
                for (int j = i; j < Math.min(i + k, n); ++j) {
                    x += s.charAt(j) - '0';
                }
                t.append(x);
            }
            s = t.toString();
        }
        return s;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2243_Calculate_Digit_Sum_of_a_String _tcSol = new Solution2243_Calculate_Digit_Sum_of_a_String();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "s = \"11111222223\", k = 3");
        try {
            String s = "11111222223";
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.digitSum(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"135\"");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "s = \"00000000\", k = 3");
        try {
            String s = "00000000";
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.digitSum(s, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "\"000\"");
        System.out.println();
    }
}