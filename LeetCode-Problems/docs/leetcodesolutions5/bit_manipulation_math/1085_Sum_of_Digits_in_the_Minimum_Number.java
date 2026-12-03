import util.*;

class Solution1085_Sum_of_Digits_in_the_Minimum_Number {
    public int sumOfDigits(int[] nums) {
        int x = 100;
        for (int v : nums) {
            x = Math.min(x, v);
        }
        int s = 0;
        for (; x > 0; x /= 10) {
            s += x % 10;
        }
        return s & 1 ^ 1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1085_Sum_of_Digits_in_the_Minimum_Number _tcSol = new Solution1085_Sum_of_Digits_in_the_Minimum_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [34,23,1,24,75,33,54,8]");
        try {
            int[] nums = new int[]{34, 23, 1, 24, 75, 33, 54, 8};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfDigits(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [99,77,33,66,55]");
        try {
            int[] nums = new int[]{99, 77, 33, 66, 55};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sumOfDigits(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}