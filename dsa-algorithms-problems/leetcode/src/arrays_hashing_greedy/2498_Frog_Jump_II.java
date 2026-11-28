package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2498_Frog_Jump_II {
    public int maxJump(int[] stones) {
        int ans = stones[1] - stones[0];
        for (int i = 2; i < stones.length; ++i) {
            ans = Math.max(ans, stones[i] - stones[i - 2]);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2498_Frog_Jump_II _tcSol = new Solution2498_Frog_Jump_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "stones = [0,2,5,6,7]");
        try {
            int[] stones = new int[]{0, 2, 5, 6, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxJump(stones)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "stones = [0,3,9]");
        try {
            int[] stones = new int[]{0, 3, 9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxJump(stones)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();
    }
}