import util.*;

class Solution0190_Reverse_Bits {
    // you need treat n as an unsigned value
    public int reverseBits(int n) {
        int ans = 0;
        for (int i = 0; i < 32 && n != 0; ++i) {
            ans |= (n & 1) << (31 - i);
            n >>>= 1;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0190_Reverse_Bits _tcSol = new Solution0190_Reverse_Bits();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 43261596");
        try {
            int n = 43261596;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseBits(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "964176192");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 2147483644");
        try {
            int n = 2147483644;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.reverseBits(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1073741822");
        System.out.println();
    }
}