import util.*;

class Solution2507_Smallest_Value_After_Replacing_With_Sum_of_Prime_Factors {
    public int smallestValue(int n) {
        while (true) {
            int t = n, s = 0;
            for (int i = 2; i <= n / i; ++i) {
                while (n % i == 0) {
                    s += i;
                    n /= i;
                }
            }
            if (n > 1) {
                s += n;
            }
            if (s == t) {
                return s;
            }
            n = s;
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2507_Smallest_Value_After_Replacing_With_Sum_of_Prime_Factors _tcSol = new Solution2507_Smallest_Value_After_Replacing_With_Sum_of_Prime_Factors();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 15");
        try {
            int n = 15;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestValue(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 3");
        try {
            int n = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestValue(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}