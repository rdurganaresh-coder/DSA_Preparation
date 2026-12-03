import util.*;

class Solution2369_Check_if_There_is_a_Valid_Partition_For_The_Array_2 {
    public boolean validPartition(int[] nums) {
        int n = nums.length;
        boolean[] f = new boolean[n + 1];
        f[0] = true;
        for (int i = 1; i <= n; ++i) {
            boolean a = i - 2 >= 0 && nums[i - 1] == nums[i - 2];
            boolean b = i - 3 >= 0 && nums[i - 1] == nums[i - 2] && nums[i - 2] == nums[i - 3];
            boolean c
                = i - 3 >= 0 && nums[i - 1] - nums[i - 2] == 1 && nums[i - 2] - nums[i - 3] == 1;
            f[i] = (a && f[i - 2]) || ((b || c) && f[i - 3]);
        }
        return f[n];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2369_Check_if_There_is_a_Valid_Partition_For_The_Array_2 _tcSol = new Solution2369_Check_if_There_is_a_Valid_Partition_For_The_Array_2();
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