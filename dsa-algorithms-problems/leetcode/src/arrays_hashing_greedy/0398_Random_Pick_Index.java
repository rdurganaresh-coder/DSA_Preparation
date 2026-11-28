package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import java.util.Random;

class Solution0398_Random_Pick_Index {
    private int[] nums;
    private Random random = new Random();

    public Solution0398_Random_Pick_Index(int[] nums) {
        this.nums = nums;
    }

    public int pick(int target) {
        int n = 0, ans = 0;
        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] == target) {
                ++n;
                int x = 1 + random.nextInt(n);
                if (x == n) {
                    ans = i;
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (fallback runner: unsupported types (int pick(...))) =====
    public static void main(String[] args) {
        System.out.println("Running Solution0398_Random_Pick_Index (unsupported types (int pick(...)))");
        System.out.println("  Status  : Ready (custom constructor/method required)");
    }
}

/**
 * Your Solution0398_Random_Pick_Index object will be instantiated and called as such:
 * Solution0398_Random_Pick_Index obj = new Solution0398_Random_Pick_Index(nums);
 * int param_1 = obj.pick(target);
 */