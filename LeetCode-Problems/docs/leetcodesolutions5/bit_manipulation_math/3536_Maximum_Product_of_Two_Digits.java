import util.*;

class Solution3536_Maximum_Product_of_Two_Digits {
    public int maxProduct(int n) {
        int a = 0, b = 0;
        for (; n > 0; n /= 10) {
            int x = n % 10;
            if (a < x) {
                b = a;
                a = x;
            } else if (b < x) {
                b = x;
            }
        }
        return a * b;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3536_Maximum_Product_of_Two_Digits _tcSol = new Solution3536_Maximum_Product_of_Two_Digits();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 31");
        try {
            int n = 31;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProduct(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 22");
        try {
            int n = 22;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProduct(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 124");
        try {
            int n = 124;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxProduct(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();
    }
}