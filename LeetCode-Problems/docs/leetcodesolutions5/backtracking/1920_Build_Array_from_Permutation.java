import util.*;

class Solution1920_Build_Array_from_Permutation {
    public int[] buildArray(int[] nums) {
        int[] ans = new int[nums.length];
        for (int i = 0; i < nums.length; ++i) {
            ans[i] = nums[nums[i]];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1920_Build_Array_from_Permutation _tcSol = new Solution1920_Build_Array_from_Permutation();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,2,1,5,3,4]");
        try {
            int[] nums = new int[]{0, 2, 1, 5, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.buildArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0,1,2,4,5,3]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5,0,1,2,3,4]");
        try {
            int[] nums = new int[]{5, 0, 1, 2, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.buildArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[4,5,0,1,2,3]");
        System.out.println();
    }
}