package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2009_Minimum_Number_of_Operations_to_Make_Array_Continuous {
    public int minOperations(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int m = 1;
        for (int i = 1; i < n; ++i) {
            if (nums[i] != nums[i - 1]) {
                nums[m++] = nums[i];
            }
        }
        int ans = n;
        for (int i = 0; i < m; ++i) {
            int j = search(nums, nums[i] + n - 1, i, m);
            ans = Math.min(ans, n - (j - i));
        }
        return ans;
    }

    private int search(int[] nums, int x, int left, int right) {
        while (left < right) {
            int mid = (left + right) >> 1;
            if (nums[mid] > x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2009_Minimum_Number_of_Operations_to_Make_Array_Continuous _tcSol = new Solution2009_Minimum_Number_of_Operations_to_Make_Array_Continuous();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [4,2,5,3]");
        try {
            int[] nums = new int[]{4, 2, 5, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [1,2,3,5,6]");
        try {
            int[] nums = new int[]{1, 2, 3, 5, 6};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [1,10,100,1000]");
        try {
            int[] nums = new int[]{1, 10, 100, 1000};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}