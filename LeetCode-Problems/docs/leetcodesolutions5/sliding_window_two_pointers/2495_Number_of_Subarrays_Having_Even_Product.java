import util.*;

class Solution2495_Number_of_Subarrays_Having_Even_Product {
    public long evenProduct(int[] nums) {
        long ans = 0;
        int last = -1;
        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] % 2 == 0) {
                last = i;
            }
            ans += last + 1;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2495_Number_of_Subarrays_Having_Even_Product _tcSol = new Solution2495_Number_of_Subarrays_Having_Even_Product();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [9,6,7,13]");
        try {
            int[] nums = new int[]{9, 6, 7, 13};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.evenProduct(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [7,3,5]");
        try {
            int[] nums = new int[]{7, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.evenProduct(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}