import util.*;

class Solution2997_Minimum_Number_of_Operations_to_Make_Array_XOR_Equal_to_K {
    public int minOperations(int[] nums, int k) {
        for (int x : nums) {
            k ^= x;
        }
        return Integer.bitCount(k);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2997_Minimum_Number_of_Operations_to_Make_Array_XOR_Equal_to_K _tcSol = new Solution2997_Minimum_Number_of_Operations_to_Make_Array_XOR_Equal_to_K();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,1,3,4], k = 1");
        try {
            int[] nums = new int[]{2, 1, 3, 4};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,0,2,0], k = 0");
        try {
            int[] nums = new int[]{2, 0, 2, 0};
            int k = 0;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}