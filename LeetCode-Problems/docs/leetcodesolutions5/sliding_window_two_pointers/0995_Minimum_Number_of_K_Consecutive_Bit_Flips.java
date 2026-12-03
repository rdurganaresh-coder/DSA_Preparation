import util.*;

class Solution0995_Minimum_Number_of_K_Consecutive_Bit_Flips {
    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        int[] d = new int[n + 1];
        int ans = 0, s = 0;
        for (int i = 0; i < n; ++i) {
            s += d[i];
            if (s % 2 == nums[i]) {
                if (i + k > n) {
                    return -1;
                }
                ++d[i];
                --d[i + k];
                ++s;
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0995_Minimum_Number_of_K_Consecutive_Bit_Flips _tcSol = new Solution0995_Minimum_Number_of_K_Consecutive_Bit_Flips();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,1,0], k = 1");
        try {
            int[] nums = new int[]{0, 1, 0};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minKBitFlips(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1,0], k = 2");
        try {
            int[] nums = new int[]{1, 1, 0};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minKBitFlips(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [0,0,0,1,0,1,1,0], k = 3");
        try {
            int[] nums = new int[]{0, 0, 0, 1, 0, 1, 1, 0};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minKBitFlips(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}
