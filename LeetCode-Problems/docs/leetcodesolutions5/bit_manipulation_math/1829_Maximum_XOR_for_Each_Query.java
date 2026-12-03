import util.*;

class Solution1829_Maximum_XOR_for_Each_Query {
    public int[] getMaximumXor(int[] nums, int maximumBit) {
        int n = nums.length;
        int xs = 0;
        for (int x : nums) {
            xs ^= x;
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            int x = nums[n - i - 1];
            int k = 0;
            for (int j = maximumBit - 1; j >= 0; --j) {
                if (((xs >> j) & 1) == 0) {
                    k |= 1 << j;
                }
            }
            ans[i] = k;
            xs ^= x;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1829_Maximum_XOR_for_Each_Query _tcSol = new Solution1829_Maximum_XOR_for_Each_Query();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,1,1,3], maximumBit = 2");
        try {
            int[] nums = new int[]{0, 1, 1, 3};
            int maximumBit = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getMaximumXor(nums, maximumBit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,3,2,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,3,4,7], maximumBit = 3");
        try {
            int[] nums = new int[]{2, 3, 4, 7};
            int maximumBit = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getMaximumXor(nums, maximumBit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[5,2,6,5]");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [0,1,2,2,5,7], maximumBit = 3");
        try {
            int[] nums = new int[]{0, 1, 2, 2, 5, 7};
            int maximumBit = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getMaximumXor(nums, maximumBit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,3,6,4,6,7]");
        System.out.println();
    }
}