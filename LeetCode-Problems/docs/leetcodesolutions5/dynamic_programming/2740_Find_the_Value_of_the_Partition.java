import util.*;

class Solution2740_Find_the_Value_of_the_Partition {
    public int findValueOfPartition(int[] nums) {
        Arrays.sort(nums);
        int ans = 1 << 30;
        for (int i = 1; i < nums.length; ++i) {
            ans = Math.min(ans, nums[i] - nums[i - 1]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2740_Find_the_Value_of_the_Partition _tcSol = new Solution2740_Find_the_Value_of_the_Partition();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,3,2,4]");
        try {
            int[] nums = new int[]{1, 3, 2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findValueOfPartition(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [100,1,10]");
        try {
            int[] nums = new int[]{100, 1, 10};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findValueOfPartition(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();
    }
}