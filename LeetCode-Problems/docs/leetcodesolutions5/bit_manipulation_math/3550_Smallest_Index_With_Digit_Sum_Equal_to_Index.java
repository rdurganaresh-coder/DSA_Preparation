import util.*;

class Solution3550_Smallest_Index_With_Digit_Sum_Equal_to_Index {
    public int smallestIndex(int[] nums) {
        for (int i = 0; i < nums.length; ++i) {
            int s = 0;
            while (nums[i] != 0) {
                s += nums[i] % 10;
                nums[i] /= 10;
            }
            if (s == i) {
                return i;
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3550_Smallest_Index_With_Digit_Sum_Equal_to_Index _tcSol = new Solution3550_Smallest_Index_With_Digit_Sum_Equal_to_Index();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,3,2]");
        try {
            int[] nums = new int[]{1, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestIndex(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,10,11]");
        try {
            int[] nums = new int[]{1, 10, 11};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestIndex(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,3]");
        try {
            int[] nums = new int[]{1, 2, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestIndex(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}