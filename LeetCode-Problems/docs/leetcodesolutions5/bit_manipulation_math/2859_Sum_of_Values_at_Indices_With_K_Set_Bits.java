import util.*;

class Solution2859_Sum_of_Values_at_Indices_With_K_Set_Bits {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int ans = 0;
        for (int i = 0; i < nums.size(); i++) {
            if (Integer.bitCount(i) == k) {
                ans += nums.get(i);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2859_Sum_of_Values_at_Indices_With_K_Set_Bits _tcSol = new Solution2859_Sum_of_Values_at_Indices_With_K_Set_Bits();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,10,1,5,2], k = 1");
        try {
            List<Integer> nums = LeetCodeUtils.list(5, 10, 1, 5, 2);
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumIndicesWithKSetBits(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "13");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,3,2,1], k = 2");
        try {
            List<Integer> nums = LeetCodeUtils.list(4, 3, 2, 1);
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumIndicesWithKSetBits(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}