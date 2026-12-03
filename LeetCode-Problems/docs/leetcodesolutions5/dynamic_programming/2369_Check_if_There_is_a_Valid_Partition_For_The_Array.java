import util.*;

class Solution2369_Check_if_There_is_a_Valid_Partition_For_The_Array {
    private int n;
    private int[] nums;
    private Boolean[] f;

    public boolean validPartition(int[] nums) {
        n = nums.length;
        this.nums = nums;
        f = new Boolean[n];
        return dfs(0);
    }

    private boolean dfs(int i) {
        if (i >= n) {
            return true;
        }
        if (f[i] != null) {
            return f[i];
        }
        boolean a = i + 1 < n && nums[i] == nums[i + 1];
        boolean b = i + 2 < n && nums[i] == nums[i + 1] && nums[i + 1] == nums[i + 2];
        boolean c = i + 2 < n && nums[i + 1] - nums[i] == 1 && nums[i + 2] - nums[i + 1] == 1;
        return f[i] = ((a && dfs(i + 2)) || ((b || c) && dfs(i + 3)));
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2369_Check_if_There_is_a_Valid_Partition_For_The_Array _tcSol = new Solution2369_Check_if_There_is_a_Valid_Partition_For_The_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,4,4,5,6]");
        try {
            int[] nums = new int[]{4, 4, 4, 5, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validPartition(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,1,1,2]");
        try {
            int[] nums = new int[]{1, 1, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.validPartition(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
