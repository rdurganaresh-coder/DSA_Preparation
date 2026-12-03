import util.*;

class Solution1281_Subtract_the_Product_and_Sum_of_Digits_of_an_Integer {
    public int subtractProductAndSum(int n) {
        int x = 1, y = 0;
        for (; n > 0; n /= 10) {
            int v = n % 10;
            x *= v;
            y += v;
        }
        return x - y;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1281_Subtract_the_Product_and_Sum_of_Digits_of_an_Integer _tcSol = new Solution1281_Subtract_the_Product_and_Sum_of_Digits_of_an_Integer();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 234");
        try {
            int n = 234;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subtractProductAndSum(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 4421");
        try {
            int n = 4421;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.subtractProductAndSum(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "21");
        System.out.println();
    }
}