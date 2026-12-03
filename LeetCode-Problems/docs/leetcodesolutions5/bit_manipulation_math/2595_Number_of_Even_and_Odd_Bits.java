import util.*;

class Solution2595_Number_of_Even_and_Odd_Bits {
    public int[] evenOddBit(int n) {
        int[] ans = new int[2];
        for (int i = 0; n > 0; n >>= 1, i ^= 1) {
            ans[i] += n & 1;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2595_Number_of_Even_and_Odd_Bits _tcSol = new Solution2595_Number_of_Even_and_Odd_Bits();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 50");
        try {
            int n = 50;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.evenOddBit(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[1,2]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 2");
        try {
            int n = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.evenOddBit(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1]");
        System.out.println();
    }
}