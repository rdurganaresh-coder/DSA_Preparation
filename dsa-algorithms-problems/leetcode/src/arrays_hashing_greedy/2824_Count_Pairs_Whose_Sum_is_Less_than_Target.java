package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.Collections;
import java.util.List;

class Solution2824_Count_Pairs_Whose_Sum_is_Less_than_Target {
    public int countPairs(List<Integer> nums, int target) {
        Collections.sort(nums);
        int ans = 0;
        for (int j = 0; j < nums.size(); ++j) {
            int x = nums.get(j);
            int i = search(nums, target - x, j);
            ans += i;
        }
        return ans;
    }

    private int search(List<Integer> nums, int x, int r) {
        int l = 0;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums.get(mid) >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2824_Count_Pairs_Whose_Sum_is_Less_than_Target _tcSol = new Solution2824_Count_Pairs_Whose_Sum_is_Less_than_Target();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [-1,1,2,3,1], target = 2");
        try {
            List<Integer> nums = LeetCodeUtils.list(-1, 1, 2, 3, 1);
            int target = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPairs(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [-6,2,5,-2,-7,-1,3], target = -2");
        try {
            List<Integer> nums = LeetCodeUtils.list(-6, 2, 5, -2, -7, -1, 3);
            int target = -2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countPairs(nums, target)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();
    }
}