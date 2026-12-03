import util.*;

class Solution3202_Find_the_Maximum_Length_of_Valid_Subsequence_II {
    public int maximumLength(int[] nums, int k) {
        int[][] f = new int[k][k];
        int ans = 0;
        for (int x : nums) {
            x %= k;
            for (int j = 0; j < k; ++j) {
                int y = (j - x + k) % k;
                f[x][y] = f[y][x] + 1;
                ans = Math.max(ans, f[x][y]);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3202_Find_the_Maximum_Length_of_Valid_Subsequence_II _tcSol = new Solution3202_Find_the_Maximum_Length_of_Valid_Subsequence_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,4,5], k = 2");
        try {
            int[] nums = new int[]{1, 2, 3, 4, 5};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumLength(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,4,2,3,1,4], k = 3");
        try {
            int[] nums = new int[]{1, 4, 2, 3, 1, 4};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumLength(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}