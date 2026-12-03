import util.*;

class Solution2389_Longest_Subsequence_With_Limited_Sum {
    public int[] answerQueries(int[] nums, int[] queries) {
        Arrays.sort(nums);
        for (int i = 1; i < nums.length; ++i) {
            nums[i] += nums[i - 1];
        }
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            int j = Arrays.binarySearch(nums, queries[i] + 1);
            ans[i] = j < 0 ? -j - 1 : j;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2389_Longest_Subsequence_With_Limited_Sum _tcSol = new Solution2389_Longest_Subsequence_With_Limited_Sum();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,5,2,1], queries = [3,10,21]");
        try {
            int[] nums = new int[]{4, 5, 2, 1};
            int[] queries = new int[]{3, 10, 21};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.answerQueries(nums, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[2,3,4]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,3,4,5], queries = [1]");
        try {
            int[] nums = new int[]{2, 3, 4, 5};
            int[] queries = new int[]{1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.answerQueries(nums, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[0]");
        System.out.println();
    }
}