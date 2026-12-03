import util.*;

class Solution2441_Largest_Positive_Integer_That_Exists_With_Its_Negative {
    public int findMaxK(int[] nums) {
        int ans = -1;
        Set<Integer> s = new HashSet<>();
        for (int x : nums) {
            s.add(x);
        }
        for (int x : s) {
            if (s.contains(-x)) {
                ans = Math.max(ans, x);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2441_Largest_Positive_Integer_That_Exists_With_Its_Negative _tcSol = new Solution2441_Largest_Positive_Integer_That_Exists_With_Its_Negative();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [-1,2,-3,3]");
        try {
            int[] nums = new int[]{-1, 2, -3, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaxK(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [-1,10,6,7,-7,1]");
        try {
            int[] nums = new int[]{-1, 10, 6, 7, -7, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaxK(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [-10,8,6,7,-2,-3]");
        try {
            int[] nums = new int[]{-10, 8, 6, 7, -2, -3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaxK(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}