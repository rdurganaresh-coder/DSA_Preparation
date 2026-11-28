package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution2602_Minimum_Operations_to_Make_All_Array_Elements_Equal {
    public List<Long> minOperations(int[] nums, int[] queries) {
        Arrays.sort(nums);
        int n = nums.length;
        long[] s = new long[n + 1];
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
        }
        List<Long> ans = new ArrayList<>();
        for (int x : queries) {
            int i = search(nums, x + 1);
            long t = s[n] - s[i] - 1L * (n - i) * x;
            i = search(nums, x);
            t += 1L * x * i - s[i];
            ans.add(t);
        }
        return ans;
    }

    private int search(int[] nums, int x) {
        int l = 0, r = nums.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2602_Minimum_Operations_to_Make_All_Array_Elements_Equal _tcSol = new Solution2602_Minimum_Operations_to_Make_All_Array_Elements_Equal();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [3,1,6,8], queries = [1,5]");
        try {
            int[] nums = new int[]{3, 1, 6, 8};
            int[] queries = new int[]{1, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[14,10]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,9,6,3], queries = [10]");
        try {
            int[] nums = new int[]{2, 9, 6, 3};
            int[] queries = new int[]{10};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minOperations(nums, queries)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[20]");
        System.out.println();
    }
}