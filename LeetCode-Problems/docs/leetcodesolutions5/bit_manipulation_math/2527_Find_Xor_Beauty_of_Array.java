import util.*;

class Solution2527_Find_Xor_Beauty_of_Array {
    public int xorBeauty(int[] nums) {
        int ans = 0;
        for (int x : nums) {
            ans ^= x;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2527_Find_Xor_Beauty_of_Array _tcSol = new Solution2527_Find_Xor_Beauty_of_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,4]");
        try {
            int[] nums = new int[]{1, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.xorBeauty(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [15,45,20,2,34,35,5,44,32,30]");
        try {
            int[] nums = new int[]{15, 45, 20, 2, 34, 35, 5, 44, 32, 30};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.xorBeauty(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "34");
        System.out.println();
    }
}