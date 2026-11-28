package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2165_Smallest_Value_of_the_Rearranged_Number {
    public long smallestNumber(long num) {
        boolean neg = num < 0;
        num = Math.abs(num);
        int[] cnt = new int[10];
        while (num > 0) {
            ++cnt[(int) (num % 10)];
            num /= 10;
        }
        long ans = 0;
        if (neg) {
            for (int i = 9; i >= 0; --i) {
                while (cnt[i] > 0) {
                    ans = ans * 10 + i;
                    --cnt[i];
                }
            }
            return -ans;
        }
        if (cnt[0] > 0) {
            for (int i = 1; i < 10; ++i) {
                if (cnt[i] > 0) {
                    --cnt[i];
                    ans = i;
                    break;
                }
            }
        }
        for (int i = 0; i < 10; ++i) {
            while (cnt[i] > 0) {
                ans = ans * 10 + i;
                --cnt[i];
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2165_Smallest_Value_of_the_Rearranged_Number _tcSol = new Solution2165_Smallest_Value_of_the_Rearranged_Number();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "num = 310");
        try {
            long num = 310L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestNumber(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "103");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "num = -7605");
        try {
            long num = -7605L;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestNumber(num)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-7650");
        System.out.println();
    }
}
