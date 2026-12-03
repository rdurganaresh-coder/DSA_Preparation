import util.*;

class Solution1004_Max_Consecutive_Ones_III {
    public int longestOnes(int[] nums, int k) {
        int l = 0, cnt = 0;
        for (int x : nums) {
            cnt += x ^ 1;
            if (cnt > k) {
                cnt -= nums[l++] ^ 1;
            }
        }
        return nums.length - l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1004_Max_Consecutive_Ones_III _tcSol = new Solution1004_Max_Consecutive_Ones_III();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2");
        try {
            int[] nums = new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestOnes(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3");
        try {
            int[] nums = new int[]{0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.longestOnes(nums, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();
    }
}