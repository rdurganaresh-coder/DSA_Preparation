import util.*;

class Solution1486_XOR_Operation_in_an_Array {
    public int xorOperation(int n, int start) {
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            ans ^= start + 2 * i;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1486_XOR_Operation_in_an_Array _tcSol = new Solution1486_XOR_Operation_in_an_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 5, start = 0");
        try {
            int n = 5;
            int start = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.xorOperation(n, start)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 4, start = 3");
        try {
            int n = 4;
            int start = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.xorOperation(n, start)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "8");
        System.out.println();
    }
}