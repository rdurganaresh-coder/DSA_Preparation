package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2404_Most_Frequent_Even_Element {
    public int mostFrequentEven(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            if (x % 2 == 0) {
                cnt.merge(x, 1, Integer::sum);
            }
        }
        int ans = -1, mx = 0;
        for (var e : cnt.entrySet()) {
            int x = e.getKey(), v = e.getValue();
            if (mx < v || (mx == v && ans > x)) {
                ans = x;
                mx = v;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2404_Most_Frequent_Even_Element _tcSol = new Solution2404_Most_Frequent_Even_Element();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [0,1,2,2,4,4,1]");
        try {
            int[] nums = new int[]{0, 1, 2, 2, 4, 4, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mostFrequentEven(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [4,4,4,9,2,4]");
        try {
            int[] nums = new int[]{4, 4, 4, 9, 2, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mostFrequentEven(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [29,47,21,41,13,37,25,7]");
        try {
            int[] nums = new int[]{29, 47, 21, 41, 13, 37, 25, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.mostFrequentEven(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}