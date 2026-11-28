package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2190_Most_Frequent_Number_Following_Key_In_an_Array {
    public int mostFrequent(int[] nums, int key) {
        int[] cnt = new int[1001];
        int ans = 0, mx = 0;
        for (int i = 0; i < nums.length - 1; ++i) {
            if (nums[i] == key) {
                if (mx < ++cnt[nums[i + 1]]) {
                    mx = cnt[nums[i + 1]];
                    ans = nums[i + 1];
                }
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2190_Most_Frequent_Number_Following_Key_In_an_Array _tcSol = new Solution2190_Most_Frequent_Number_Following_Key_In_an_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,100,200,1,100], key = 1");
        try {
            int[] nums = new int[]{1, 100, 200, 1, 100};
            int key = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mostFrequent(nums, key)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "100");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,2,2,2,3], key = 2");
        try {
            int[] nums = new int[]{2, 2, 2, 2, 3};
            int key = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mostFrequent(nums, key)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}