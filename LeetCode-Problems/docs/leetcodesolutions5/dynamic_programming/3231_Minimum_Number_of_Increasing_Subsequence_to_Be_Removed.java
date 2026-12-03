import util.*;

class Solution3231_Minimum_Number_of_Increasing_Subsequence_to_Be_Removed {
    public int minOperations(int[] nums) {
        List<Integer> g = new ArrayList<>();
        for (int x : nums) {
            int l = 0, r = g.size();
            while (l < r) {
                int mid = (l + r) >> 1;
                if (g.get(mid) < x) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            if (l == g.size()) {
                g.add(x);
            } else {
                g.set(l, x);
            }
        }
        return g.size();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3231_Minimum_Number_of_Increasing_Subsequence_to_Be_Removed _tcSol = new Solution3231_Minimum_Number_of_Increasing_Subsequence_to_Be_Removed();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [5,3,1,4,2]");
        try {
            int[] nums = new int[]{5, 3, 1, 4, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,4,5]");
        try {
            int[] nums = new int[]{1, 2, 3, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [5,4,3,2,1]");
        try {
            int[] nums = new int[]{5, 4, 3, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}