package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1387_Sort_Integers_by_The_Power_Value {
    public int getKth(int lo, int hi, int k) {
        Integer[] nums = new Integer[hi - lo + 1];
        for (int i = lo; i <= hi; ++i) {
            nums[i - lo] = i;
        }
        Arrays.sort(nums, (a, b) -> {
            int fa = f(a), fb = f(b);
            return fa == fb ? a - b : fa - fb;
        });
        return nums[k - 1];
    }

    private int f(int x) {
        int ans = 0;
        for (; x != 1; ++ans) {
            if (x % 2 == 0) {
                x /= 2;
            } else {
                x = x * 3 + 1;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1387_Sort_Integers_by_The_Power_Value _tcSol = new Solution1387_Sort_Integers_by_The_Power_Value();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "lo = 12, hi = 15, k = 2");
        try {
            int lo = 12;
            int hi = 15;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getKth(lo, hi, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "13");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "lo = 7, hi = 11, k = 4");
        try {
            int lo = 7;
            int hi = 11;
            int k = 4;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.getKth(lo, hi, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}