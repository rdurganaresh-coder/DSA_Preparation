/**
 * The rand7() API is already defined in the parent class SolBase.
 * public int rand7();
 * @return a random integer in the range 1 to 7
 */
import util.*;

class Solution0470_Implement_Rand10_Using_Rand7 extends SolBase {
    public int rand10() {
        while (true) {
            int i = rand7() - 1;
            int j = rand7();
            int x = i * 7 + j;
            if (x <= 40) {
                return x % 10 + 1;
            }
        }
    }

    // ===== Generated test cases (fallback runner: unsupported types (int rand10(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0470_Implement_Rand10_Using_Rand7 (unsupported types (int rand10(...)))");
        try {
            Solution0470_Implement_Rand10_Using_Rand7 _tcSol = new Solution0470_Implement_Rand10_Using_Rand7();
            Object _res = _tcSol.rand10();
            System.out.println("  Output  : " + LeetCodeUtils.show(_res));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
    }
}