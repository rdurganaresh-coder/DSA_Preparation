package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2459_Sort_Array_by_Moving_Items_to_Empty_Space {
    public int sortArray(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        for (int i = 0; i < n; ++i) {
            arr[i] = (nums[i] - 1 + n) % n;
        }
        int a = f(nums, 0);
        int b = f(arr, n - 1);
        return Math.min(a, b);
    }

    private int f(int[] nums, int k) {
        boolean[] vis = new boolean[nums.length];
        int cnt = 0;
        for (int i = 0; i < nums.length; ++i) {
            if (i == nums[i] || vis[i]) {
                continue;
            }
            ++cnt;
            int j = nums[i];
            while (!vis[j]) {
                vis[j] = true;
                ++cnt;
                j = nums[j];
            }
        }
        if (nums[k] != k) {
            cnt -= 2;
        }
        return cnt;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2459_Sort_Array_by_Moving_Items_to_Empty_Space _tcSol = new Solution2459_Sort_Array_by_Moving_Items_to_Empty_Space();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,2,0,3,1]");
        try {
            int[] nums = new int[]{4, 2, 0, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sortArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,4,0]");
        try {
            int[] nums = new int[]{1, 2, 3, 4, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sortArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,0,2,4,3]");
        try {
            int[] nums = new int[]{1, 0, 2, 4, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.sortArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}