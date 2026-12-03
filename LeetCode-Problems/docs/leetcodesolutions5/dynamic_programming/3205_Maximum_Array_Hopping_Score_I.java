import util.*;

class Solution3205_Maximum_Array_Hopping_Score_I {
    private Integer[] f;
    private int[] nums;
    private int n;

    public int maxScore(int[] nums) {
        n = nums.length;
        f = new Integer[n];
        this.nums = nums;
        return dfs(0);
    }

    private int dfs(int i) {
        if (f[i] != null) {
            return f[i];
        }
        f[i] = 0;
        for (int j = i + 1; j < n; ++j) {
            f[i] = Math.max(f[i], (j - i) * nums[j] + dfs(j));
        }
        return f[i];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3205_Maximum_Array_Hopping_Score_I _tcSol = new Solution3205_Maximum_Array_Hopping_Score_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,5,8]");
        try {
            int[] nums = new int[]{1, 5, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "16");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,5,2,8,9,1,3]");
        try {
            int[] nums = new int[]{4, 5, 2, 8, 9, 1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxScore(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "42");
        System.out.println();
    }
}