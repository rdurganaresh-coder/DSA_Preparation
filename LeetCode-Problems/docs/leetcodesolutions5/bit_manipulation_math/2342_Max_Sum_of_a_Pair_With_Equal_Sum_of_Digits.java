import util.*;

class Solution2342_Max_Sum_of_a_Pair_With_Equal_Sum_of_Digits {
    public int maximumSum(int[] nums) {
        int[] d = new int[100];
        int ans = -1;
        for (int v : nums) {
            int x = 0;
            for (int y = v; y > 0; y /= 10) {
                x += y % 10;
            }
            if (d[x] > 0) {
                ans = Math.max(ans, d[x] + v);
            }
            d[x] = Math.max(d[x], v);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2342_Max_Sum_of_a_Pair_With_Equal_Sum_of_Digits _tcSol = new Solution2342_Max_Sum_of_a_Pair_With_Equal_Sum_of_Digits();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [18,43,36,13,7]");
        try {
            int[] nums = new int[]{18, 43, 36, 13, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumSum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "54");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [10,12,19,14]");
        try {
            int[] nums = new int[]{10, 12, 19, 14};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumSum(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}