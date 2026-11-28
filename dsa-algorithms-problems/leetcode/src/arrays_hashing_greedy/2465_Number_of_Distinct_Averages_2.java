package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2465_Number_of_Distinct_Averages_2 {
    public int distinctAverages(int[] nums) {
        Arrays.sort(nums);
        int[] cnt = new int[201];
        int n = nums.length;
        int ans = 0;
        for (int i = 0; i < n >> 1; ++i) {
            if (++cnt[nums[i] + nums[n - i - 1]] == 1) {
                ++ans;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2465_Number_of_Distinct_Averages_2 _tcSol = new Solution2465_Number_of_Distinct_Averages_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,1,4,0,3,5]");
        try {
            int[] nums = new int[]{4, 1, 4, 0, 3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distinctAverages(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,100]");
        try {
            int[] nums = new int[]{1, 100};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distinctAverages(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}