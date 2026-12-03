import util.*;

class Solution0698_Partition_to_K_Equal_Sum_Subsets {
    private int[] nums;
    private int[] cur;
    private int s;

    public boolean canPartitionKSubsets(int[] nums, int k) {
        for (int v : nums) {
            s += v;
        }
        if (s % k != 0) {
            return false;
        }
        s /= k;
        cur = new int[k];
        Arrays.sort(nums);
        this.nums = nums;
        return dfs(nums.length - 1);
    }

    private boolean dfs(int i) {
        if (i < 0) {
            return true;
        }
        for (int j = 0; j < cur.length; ++j) {
            if (j > 0 && cur[j] == cur[j - 1]) {
                continue;
            }
            cur[j] += nums[i];
            if (cur[j] <= s && dfs(i - 1)) {
                return true;
            }
            cur[j] -= nums[i];
        }
        return false;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0698_Partition_to_K_Equal_Sum_Subsets _tcSol = new Solution0698_Partition_to_K_Equal_Sum_Subsets();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,3,2,3,5,2,1], k = 4");
        try {
            int[] nums = new int[]{4, 3, 2, 3, 5, 2, 1};
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canPartitionKSubsets(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,4], k = 3");
        try {
            int[] nums = new int[]{1, 2, 3, 4};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canPartitionKSubsets(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}