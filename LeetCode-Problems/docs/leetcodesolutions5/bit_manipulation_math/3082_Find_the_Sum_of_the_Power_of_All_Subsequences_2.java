import util.*;

class Solution3082_Find_the_Sum_of_the_Power_of_All_Subsequences_2 {
    public int sumOfPower(int[] nums, int k) {
        final int mod = (int) 1e9 + 7;
        int[] f = new int[k + 1];
        f[0] = 1;
        for (int x : nums) {
            for (int j = k; j >= 0; --j) {
                f[j] = (f[j] * 2 % mod + (j >= x ? f[j - x] : 0)) % mod;
            }
        }
        return f[k];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3082_Find_the_Sum_of_the_Power_of_All_Subsequences_2 _tcSol = new Solution3082_Find_the_Sum_of_the_Power_of_All_Subsequences_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3], k = 3");
        try {
            int[] nums = new int[]{1, 2, 3};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfPower(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,3,3], k = 5");
        try {
            int[] nums = new int[]{2, 3, 3};
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfPower(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,3], k = 7");
        try {
            int[] nums = new int[]{1, 2, 3};
            int k = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfPower(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}
