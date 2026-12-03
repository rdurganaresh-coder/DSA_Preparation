import util.*;

class Solution2419_Longest_Subarray_With_Maximum_Bitwise_AND {
    public int longestSubarray(int[] nums) {
        int mx = Arrays.stream(nums).max().getAsInt();
        int ans = 0, cnt = 0;
        for (int x : nums) {
            if (x == mx) {
                ans = Math.max(ans, ++cnt);
            } else {
                cnt = 0;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2419_Longest_Subarray_With_Maximum_Bitwise_AND _tcSol = new Solution2419_Longest_Subarray_With_Maximum_Bitwise_AND();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,3,3,2,2]");
        try {
            int[] nums = new int[]{1, 2, 3, 3, 2, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSubarray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,4]");
        try {
            int[] nums = new int[]{1, 2, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestSubarray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
