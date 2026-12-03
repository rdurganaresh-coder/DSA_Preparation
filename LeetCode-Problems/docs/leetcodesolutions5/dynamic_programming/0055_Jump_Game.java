import util.*;

class Solution0055_Jump_Game {
    public boolean canJump(int[] nums) {
        int mx = 0;
        for (int i = 0; i < nums.length; ++i) {
            if (mx < i) {
                return false;
            }
            mx = Math.max(mx, i + nums[i]);
        }
        return true;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0055_Jump_Game _tcSol = new Solution0055_Jump_Game();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [2,3,1,1,4]");
        try {
            int[] nums = new int[]{2, 3, 1, 1, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canJump(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [3,2,1,0,4]");
        try {
            int[] nums = new int[]{3, 2, 1, 0, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canJump(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}