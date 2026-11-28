package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3180_Maximum_Total_Reward_Using_Operations_I {
    private int[] nums;
    private Integer[] f;

    public int maxTotalReward(int[] rewardValues) {
        nums = rewardValues;
        Arrays.sort(nums);
        int n = nums.length;
        f = new Integer[nums[n - 1] << 1];
        return dfs(0);
    }

    private int dfs(int x) {
        if (f[x] != null) {
            return f[x];
        }
        int i = Arrays.binarySearch(nums, x + 1);
        i = i < 0 ? -i - 1 : i;
        int ans = 0;
        for (; i < nums.length; ++i) {
            ans = Math.max(ans, nums[i] + dfs(x + nums[i]));
        }
        return f[x] = ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3180_Maximum_Total_Reward_Using_Operations_I _tcSol = new Solution3180_Maximum_Total_Reward_Using_Operations_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "rewardValues = [1,1,3,3]");
        try {
            int[] rewardValues = new int[]{1, 1, 3, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxTotalReward(rewardValues)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "rewardValues = [1,6,4,3,2]");
        try {
            int[] rewardValues = new int[]{1, 6, 4, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxTotalReward(rewardValues)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "11");
        System.out.println();
    }
}