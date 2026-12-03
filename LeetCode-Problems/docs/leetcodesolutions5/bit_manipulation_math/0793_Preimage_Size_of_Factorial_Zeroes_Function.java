import util.*;

class Solution0793_Preimage_Size_of_Factorial_Zeroes_Function {
    public int preimageSizeFZF(int k) {
        return g(k + 1) - g(k);
    }

    private int g(int k) {
        long left = 0, right = 5L * k;
        while (left < right) {
            long mid = (left + right) >> 1;
            if (f(mid) >= k) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return (int) left;
    }

    private int f(long x) {
        if (x == 0) {
            return 0;
        }
        return (int) (x / 5) + f(x / 5);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0793_Preimage_Size_of_Factorial_Zeroes_Function _tcSol = new Solution0793_Preimage_Size_of_Factorial_Zeroes_Function();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "k = 0");
        try {
            int k = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.preimageSizeFZF(k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "k = 5");
        try {
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.preimageSizeFZF(k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "k = 3");
        try {
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.preimageSizeFZF(k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}