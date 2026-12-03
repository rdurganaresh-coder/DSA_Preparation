import util.*;

class Solution0258_Add_Digits {
    public int addDigits(int num) {
        return (num - 1) % 9 + 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0258_Add_Digits _tcSol = new Solution0258_Add_Digits();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 38");
        try {
            int num = 38;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.addDigits(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 0");
        try {
            int num = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.addDigits(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}