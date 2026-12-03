import util.*;

class Solution0561_Array_Partition {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        for (int i = 0; i < nums.length; i += 2) {
            ans += nums[i];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0561_Array_Partition _tcSol = new Solution0561_Array_Partition();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,4,3,2]");
        try {
            int[] nums = new int[]{1, 4, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.arrayPairSum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [6,2,6,5,1,2]");
        try {
            int[] nums = new int[]{6, 2, 6, 5, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.arrayPairSum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();
    }
}