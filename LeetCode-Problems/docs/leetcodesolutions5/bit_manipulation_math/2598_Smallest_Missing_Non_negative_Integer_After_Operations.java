import util.*;

class Solution2598_Smallest_Missing_Non_negative_Integer_After_Operations {
    public int findSmallestInteger(int[] nums, int value) {
        int[] cnt = new int[value];
        for (int x : nums) {
            ++cnt[(x % value + value) % value];
        }
        for (int i = 0;; ++i) {
            if (cnt[i % value]-- == 0) {
                return i;
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2598_Smallest_Missing_Non_negative_Integer_After_Operations _tcSol = new Solution2598_Smallest_Missing_Non_negative_Integer_After_Operations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,-10,7,13,6,8], value = 5");
        try {
            int[] nums = new int[]{1, -10, 7, 13, 6, 8};
            int value = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSmallestInteger(nums, value)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,-10,7,13,6,8], value = 7");
        try {
            int[] nums = new int[]{1, -10, 7, 13, 6, 8};
            int value = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSmallestInteger(nums, value)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}