import util.*;

class Solution0416_Partition_Equal_Subset_Sum {
    public boolean canPartition(int[] nums) {
        // int s = Arrays.stream(nums).sum();
        int s = 0;
        for (int x : nums) {
            s += x;
        }
        if (s % 2 == 1) {
            return false;
        }
        int n = nums.length;
        int m = s >> 1;
        boolean[][] f = new boolean[n + 1][m + 1];
        f[0][0] = true;
        for (int i = 1; i <= n; ++i) {
            int x = nums[i - 1];
            for (int j = 0; j <= m; ++j) {
                f[i][j] = f[i - 1][j] || (j >= x && f[i - 1][j - x]);
            }
        }
        return f[n][m];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0416_Partition_Equal_Subset_Sum _tcSol = new Solution0416_Partition_Equal_Subset_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,5,11,5]");
        try {
            int[] nums = new int[]{1, 5, 11, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canPartition(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,5]");
        try {
            int[] nums = new int[]{1, 2, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canPartition(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}