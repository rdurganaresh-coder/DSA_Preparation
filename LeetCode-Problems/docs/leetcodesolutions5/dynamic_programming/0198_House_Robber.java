import util.*;

class Solution0198_House_Robber {
    private Integer[] f;
    private int[] nums;

    public int rob(int[] nums) {
        this.nums = nums;
        f = new Integer[nums.length];
        return dfs(0);
    }

    private int dfs(int i) {
        if (i >= nums.length) {
            return 0;
        }
        if (f[i] == null) {
            f[i] = Math.max(nums[i] + dfs(i + 2), dfs(i + 1));
        }
        return f[i];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0198_House_Robber _tcSol = new Solution0198_House_Robber();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,1]");
        try {
            int[] nums = new int[]{1, 2, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rob(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,7,9,3,1]");
        try {
            int[] nums = new int[]{2, 7, 9, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.rob(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();
    }
}
