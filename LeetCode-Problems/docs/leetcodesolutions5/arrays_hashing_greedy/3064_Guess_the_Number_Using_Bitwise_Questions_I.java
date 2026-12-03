/**
 * Definition of commonSetBits API (defined in the parent class Problem).
 * int commonSetBits(int num);
 */

import util.*;

class Solution3064_Guess_the_Number_Using_Bitwise_Questions_I extends Problem {
    public int findNumber() {
        int n = 0;
        for (int i = 0; i < 32; ++i) {
            if (commonSetBits(1 << i) > 0) {
                n |= 1 << i;
            }
        }
        return n;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int findNumber(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution3064_Guess_the_Number_Using_Bitwise_Questions_I (unsupported types (int findNumber(...)))");
        try {
            Solution3064_Guess_the_Number_Using_Bitwise_Questions_I _tcSol = new Solution3064_Guess_the_Number_Using_Bitwise_Questions_I();
            Object _res = _tcSol.findNumber();
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}