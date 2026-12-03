import util.*;

class Solution3192_Minimum_Operations_to_Make_Binary_Array_Elements_Equal_to_One_II {
    public int minOperations(int[] nums) {
        int ans = 0, v = 0;
        for (int x : nums) {
            x ^= v;
            if (x == 0) {
                v ^= 1;
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3192_Minimum_Operations_to_Make_Binary_Array_Elements_Equal_to_One_II _tcSol = new Solution3192_Minimum_Operations_to_Make_Binary_Array_Elements_Equal_to_One_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,1,1,0,1]");
        try {
            int[] nums = new int[]{0, 1, 1, 0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,0,0,0]");
        try {
            int[] nums = new int[]{1, 0, 0, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}