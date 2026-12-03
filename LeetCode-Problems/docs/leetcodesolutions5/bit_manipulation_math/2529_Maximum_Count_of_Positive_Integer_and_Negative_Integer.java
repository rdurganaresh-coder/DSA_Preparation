import util.*;

class Solution2529_Maximum_Count_of_Positive_Integer_and_Negative_Integer {
    public int maximumCount(int[] nums) {
        int a = 0, b = 0;
        for (int x : nums) {
            if (x > 0) {
                ++a;
            } else if (x < 0) {
                ++b;
            }
        }
        return Math.max(a, b);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2529_Maximum_Count_of_Positive_Integer_and_Negative_Integer _tcSol = new Solution2529_Maximum_Count_of_Positive_Integer_and_Negative_Integer();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [-2,-1,-1,1,2,3]");
        try {
            int[] nums = new int[]{-2, -1, -1, 1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumCount(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [-3,-2,-1,0,0,1,2]");
        try {
            int[] nums = new int[]{-3, -2, -1, 0, 0, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumCount(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [5,20,66,1314]");
        try {
            int[] nums = new int[]{5, 20, 66, 1314};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumCount(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}