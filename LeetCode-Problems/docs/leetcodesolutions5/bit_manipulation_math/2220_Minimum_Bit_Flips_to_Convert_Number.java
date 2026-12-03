import util.*;

class Solution2220_Minimum_Bit_Flips_to_Convert_Number {
    public int minBitFlips(int start, int goal) {
        return Integer.bitCount(start ^ goal);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2220_Minimum_Bit_Flips_to_Convert_Number _tcSol = new Solution2220_Minimum_Bit_Flips_to_Convert_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "start = 10, goal = 7");
        try {
            int start = 10;
            int goal = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minBitFlips(start, goal)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "start = 3, goal = 4");
        try {
            int start = 3;
            int goal = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minBitFlips(start, goal)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
