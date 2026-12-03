import util.*;

class Solution1296_Divide_Array_in_Sets_of_K_Consecutive_Numbers_2 {
    public boolean isPossibleDivide(int[] nums, int k) {
        if (nums.length % k != 0) {
            return false;
        }
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        for (int x : nums) {
            tm.merge(x, 1, Integer::sum);
        }
        while (!tm.isEmpty()) {
            int x = tm.firstKey();
            for (int y = x; y < x + k; ++y) {
                int t = tm.merge(y, -1, Integer::sum);
                if (t < 0) {
                    return false;
                }
                if (t == 0) {
                    tm.remove(y);
                }
            }
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1296_Divide_Array_in_Sets_of_K_Consecutive_Numbers_2 _tcSol = new Solution1296_Divide_Array_in_Sets_of_K_Consecutive_Numbers_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,3,4,4,5,6], k = 4");
        try {
            int[] nums = new int[]{1, 2, 3, 3, 4, 4, 5, 6};
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPossibleDivide(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,2,1,2,3,4,3,4,5,9,10,11], k = 3");
        try {
            int[] nums = new int[]{3, 2, 1, 2, 3, 4, 3, 4, 5, 9, 10, 11};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPossibleDivide(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,2,3,4], k = 3");
        try {
            int[] nums = new int[]{1, 2, 3, 4};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.isPossibleDivide(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}
