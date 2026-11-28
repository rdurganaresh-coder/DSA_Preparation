package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1608_Special_Array_With_X_Elements_Greater_Than_or_Equal_X_2 {
    public int specialArray(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        for (int x = 1; x <= n; ++x) {
            int left = 0, right = n;
            while (left < right) {
                int mid = (left + right) >> 1;
                if (nums[mid] >= x) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            int cnt = n - left;
            if (cnt == x) {
                return x;
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1608_Special_Array_With_X_Elements_Greater_Than_or_Equal_X_2 _tcSol = new Solution1608_Special_Array_With_X_Elements_Greater_Than_or_Equal_X_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,5]");
        try {
            int[] nums = new int[]{3, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.specialArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [0,0]");
        try {
            int[] nums = new int[]{0, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.specialArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [0,4,3,0,4]");
        try {
            int[] nums = new int[]{0, 4, 3, 0, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.specialArray(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();
    }
}