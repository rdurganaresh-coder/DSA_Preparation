import util.*;

class Solution3158_Find_the_XOR_of_Numbers_Which_Appear_Twice {
    public int duplicateNumbersXOR(int[] nums) {
        int[] cnt = new int[51];
        int ans = 0;
        for (int x : nums) {
            if (++cnt[x] == 2) {
                ans ^= x;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3158_Find_the_XOR_of_Numbers_Which_Appear_Twice _tcSol = new Solution3158_Find_the_XOR_of_Numbers_Which_Appear_Twice();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,1,3]");
        try {
            int[] nums = new int[]{1, 2, 1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.duplicateNumbersXOR(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3]");
        try {
            int[] nums = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.duplicateNumbersXOR(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,2,1]");
        try {
            int[] nums = new int[]{1, 2, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.duplicateNumbersXOR(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}