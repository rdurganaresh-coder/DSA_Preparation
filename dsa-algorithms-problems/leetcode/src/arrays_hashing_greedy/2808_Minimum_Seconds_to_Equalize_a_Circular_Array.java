package arrays_hashing_greedy;

import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution2808_Minimum_Seconds_to_Equalize_a_Circular_Array {
    public int minimumSeconds(List<Integer> nums) {
        Map<Integer, List<Integer>> d = new HashMap<>();
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            d.computeIfAbsent(nums.get(i), k -> new ArrayList<>()).add(i);
        }
        int ans = 1 << 30;
        for (List<Integer> idx : d.values()) {
            int m = idx.size();
            int t = idx.get(0) + n - idx.get(m - 1);
            for (int i = 1; i < m; ++i) {
                t = Math.max(t, idx.get(i) - idx.get(i - 1));
            }
            ans = Math.min(ans, t / 2);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2808_Minimum_Seconds_to_Equalize_a_Circular_Array _tcSol = new Solution2808_Minimum_Seconds_to_Equalize_a_Circular_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,2,1,2]");
        try {
            List<Integer> nums = LeetCodeUtils.list(1, 2, 1, 2);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSeconds(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [2,1,3,3,2]");
        try {
            List<Integer> nums = LeetCodeUtils.list(2, 1, 3, 3, 2);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSeconds(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [5,5,5,5]");
        try {
            List<Integer> nums = LeetCodeUtils.list(5, 5, 5, 5);
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumSeconds(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}