package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0740_Delete_and_Earn {
    public int deleteAndEarn(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int[] sums = new int[10010];
        int[] select = new int[10010];
        int[] nonSelect = new int[10010];

        int maxV = 0;
        for (int x : nums) {
            sums[x] += x;
            maxV = Math.max(maxV, x);
        }

        for (int i = 1; i <= maxV; i++) {
            select[i] = nonSelect[i - 1] + sums[i];
            nonSelect[i] = Math.max(select[i - 1], nonSelect[i - 1]);
        }
        return Math.max(select[maxV], nonSelect[maxV]);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0740_Delete_and_Earn _tcSol = new Solution0740_Delete_and_Earn();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,4,2]");
        try {
            int[] nums = new int[]{3, 4, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.deleteAndEarn(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,2,3,3,3,4]");
        try {
            int[] nums = new int[]{2, 2, 3, 3, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.deleteAndEarn(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "9");
        System.out.println();
    }
}