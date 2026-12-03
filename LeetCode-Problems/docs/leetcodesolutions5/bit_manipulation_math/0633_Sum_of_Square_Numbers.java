import util.*;

class Solution0633_Sum_of_Square_Numbers {
    public boolean judgeSquareSum(int c) {
        long a = 0, b = (long) Math.sqrt(c);
        while (a <= b) {
            long s = a * a + b * b;
            if (s == c) {
                return true;
            }
            if (s < c) {
                ++a;
            } else {
                --b;
            }
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0633_Sum_of_Square_Numbers _tcSol = new Solution0633_Sum_of_Square_Numbers();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "c = 5");
        try {
            int c = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.judgeSquareSum(c)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "c = 3");
        try {
            int c = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.judgeSquareSum(c)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}