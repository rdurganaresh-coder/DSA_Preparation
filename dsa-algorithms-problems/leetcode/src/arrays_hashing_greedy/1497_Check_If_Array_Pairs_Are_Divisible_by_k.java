package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1497_Check_If_Array_Pairs_Are_Divisible_by_k {
    public boolean canArrange(int[] arr, int k) {
        int[] cnt = new int[k];
        for (int x : arr) {
            ++cnt[(x % k + k) % k];
        }
        for (int i = 1; i < k; ++i) {
            if (cnt[i] != cnt[k - i]) {
                return false;
            }
        }
        return cnt[0] % 2 == 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1497_Check_If_Array_Pairs_Are_Divisible_by_k _tcSol = new Solution1497_Check_If_Array_Pairs_Are_Divisible_by_k();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [1,2,3,4,5,10,6,7,8,9], k = 5");
        try {
            int[] arr = new int[]{1, 2, 3, 4, 5, 10, 6, 7, 8, 9};
            int k = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canArrange(arr, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [1,2,3,4,5,6], k = 7");
        try {
            int[] arr = new int[]{1, 2, 3, 4, 5, 6};
            int k = 7;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canArrange(arr, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "true");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "arr = [1,2,3,4,5,6], k = 10");
        try {
            int[] arr = new int[]{1, 2, 3, 4, 5, 6};
            int k = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canArrange(arr, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "false");
        System.out.println();
    }
}