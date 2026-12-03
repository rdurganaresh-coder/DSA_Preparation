import util.*;

class Solution2683_Neighboring_Bitwise_XOR {
    public boolean doesValidArrayExist(int[] derived) {
        int s = 0;
        for (int x : derived) {
            s ^= x;
        }
        return s == 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2683_Neighboring_Bitwise_XOR _tcSol = new Solution2683_Neighboring_Bitwise_XOR();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "derived = [1,1,0]");
        try {
            int[] derived = new int[]{1, 1, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.doesValidArrayExist(derived)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "derived = [1,1]");
        try {
            int[] derived = new int[]{1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.doesValidArrayExist(derived)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "derived = [1,0]");
        try {
            int[] derived = new int[]{1, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.doesValidArrayExist(derived)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}