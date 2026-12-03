import util.*;

class Solution2422_Merge_Operations_to_Turn_Array_Into_a_Palindrome {
    public int minimumOperations(int[] nums) {
        int i = 0, j = nums.length - 1;
        long a = nums[i], b = nums[j];
        int ans = 0;
        while (i < j) {
            if (a < b) {
                a += nums[++i];
                ++ans;
            } else if (b < a) {
                b += nums[--j];
                ++ans;
            } else {
                a = nums[++i];
                b = nums[--j];
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2422_Merge_Operations_to_Turn_Array_Into_a_Palindrome _tcSol = new Solution2422_Merge_Operations_to_Turn_Array_Into_a_Palindrome();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,3,2,1,2,3,1]");
        try {
            int[] nums = new int[]{4, 3, 2, 1, 2, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,4]");
        try {
            int[] nums = new int[]{1, 2, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}