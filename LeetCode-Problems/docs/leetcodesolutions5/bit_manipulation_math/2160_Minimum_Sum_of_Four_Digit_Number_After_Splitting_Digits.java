import util.*;

class Solution2160_Minimum_Sum_of_Four_Digit_Number_After_Splitting_Digits {
    public int minimumSum(int num) {
        int[] nums = new int[4];
        for (int i = 0; num != 0; ++i) {
            nums[i] = num % 10;
            num /= 10;
        }
        Arrays.sort(nums);
        return 10 * (nums[0] + nums[1]) + nums[2] + nums[3];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2160_Minimum_Sum_of_Four_Digit_Number_After_Splitting_Digits _tcSol = new Solution2160_Minimum_Sum_of_Four_Digit_Number_After_Splitting_Digits();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 2932");
        try {
            int num = 2932;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSum(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "52");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = 4009");
        try {
            int num = 4009;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSum(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "13");
        System.out.println();
    }
}