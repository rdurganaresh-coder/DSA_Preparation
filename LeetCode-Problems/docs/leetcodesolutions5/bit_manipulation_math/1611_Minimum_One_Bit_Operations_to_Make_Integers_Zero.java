import util.*;

class Solution1611_Minimum_One_Bit_Operations_to_Make_Integers_Zero {
    public int minimumOneBitOperations(int n) {
        int ans = 0;
        for (; n > 0; n >>= 1) {
            ans ^= n;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1611_Minimum_One_Bit_Operations_to_Make_Integers_Zero _tcSol = new Solution1611_Minimum_One_Bit_Operations_to_Make_Integers_Zero();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 3");
        try {
            int n = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOneBitOperations(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 6");
        try {
            int n = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOneBitOperations(n)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}