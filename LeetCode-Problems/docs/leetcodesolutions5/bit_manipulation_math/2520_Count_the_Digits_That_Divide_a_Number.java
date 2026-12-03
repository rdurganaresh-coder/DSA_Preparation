import util.*;

class Solution2520_Count_the_Digits_That_Divide_a_Number {
    public int countDigits(int num) {
        int ans = 0;
        for (int x = num; x > 0; x /= 10) {
            if (num % (x % 10) == 0) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2520_Count_the_Digits_That_Divide_a_Number _tcSol = new Solution2520_Count_the_Digits_That_Divide_a_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 7");
        try {
            int num = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countDigits(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 121");
        try {
            int num = 121;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countDigits(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "num = 1248");
        try {
            int num = 1248;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countDigits(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}