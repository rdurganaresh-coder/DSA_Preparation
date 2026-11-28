package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2134_Minimum_Swaps_to_Group_All_1_s_Together_II {
    public int minSwaps(int[] nums) {
        int k = Arrays.stream(nums).sum();
        int n = nums.length;
        int cnt = 0;
        for (int i = 0; i < k; ++i) {
            cnt += nums[i];
        }
        int mx = cnt;
        for (int i = k; i < n + k; ++i) {
            cnt += nums[i % n] - nums[(i - k + n) % n];
            mx = Math.max(mx, cnt);
        }
        return k - mx;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2134_Minimum_Swaps_to_Group_All_1_s_Together_II _tcSol = new Solution2134_Minimum_Swaps_to_Group_All_1_s_Together_II();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,1,0,1,1,0,0]");
        try {
            int[] nums = new int[]{0, 1, 0, 1, 1, 0, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSwaps(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0,1,1,1,0,0,1,1,0]");
        try {
            int[] nums = new int[]{0, 1, 1, 1, 0, 0, 1, 1, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSwaps(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,1,0,0,1]");
        try {
            int[] nums = new int[]{1, 1, 0, 0, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minSwaps(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}