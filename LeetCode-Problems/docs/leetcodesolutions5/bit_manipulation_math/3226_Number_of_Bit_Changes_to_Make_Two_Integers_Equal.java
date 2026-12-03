import util.*;

class Solution3226_Number_of_Bit_Changes_to_Make_Two_Integers_Equal {
    public int minChanges(int n, int k) {
        return (n & k) != k ? -1 : Integer.bitCount(n ^ k);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3226_Number_of_Bit_Changes_to_Make_Two_Integers_Equal _tcSol = new Solution3226_Number_of_Bit_Changes_to_Make_Two_Integers_Equal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "n = 13, k = 4");
        try {
            int n = 13;
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minChanges(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "n = 21, k = 21");
        try {
            int n = 21;
            int k = 21;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minChanges(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "n = 14, k = 13");
        try {
            int n = 14;
            int k = 13;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minChanges(n, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}