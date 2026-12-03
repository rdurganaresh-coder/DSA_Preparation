import util.*;

class Solution0487_Max_Consecutive_Ones_II {
    public int findMaxConsecutiveOnes(int[] nums) {
        int l = 0, cnt = 0;
        for (int x : nums) {
            cnt += x ^ 1;
            if (cnt > 1) {
                cnt -= nums[l++] ^ 1;
            }
        }
        return nums.length - l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0487_Max_Consecutive_Ones_II _tcSol = new Solution0487_Max_Consecutive_Ones_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,0,1,1,0]");
        try {
            int[] nums = new int[]{1, 0, 1, 1, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaxConsecutiveOnes(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,0,1,1,0,1]");
        try {
            int[] nums = new int[]{1, 0, 1, 1, 0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findMaxConsecutiveOnes(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}