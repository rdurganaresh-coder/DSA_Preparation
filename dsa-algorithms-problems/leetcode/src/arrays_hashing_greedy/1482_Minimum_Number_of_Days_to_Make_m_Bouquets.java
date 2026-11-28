package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1482_Minimum_Number_of_Days_to_Make_m_Bouquets {
    private int[] bloomDay;
    private int m, k;

    public int minDays(int[] bloomDay, int m, int k) {
        this.bloomDay = bloomDay;
        this.m = m;
        this.k = k;
        final int mx = (int) 1e9;
        int l = 1, r = mx + 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l > mx ? -1 : l;
    }

    private boolean check(int days) {
        int cnt = 0, cur = 0;
        for (int x : bloomDay) {
            cur = x <= days ? cur + 1 : 0;
            if (cur == k) {
                ++cnt;
                cur = 0;
            }
        }
        return cnt >= m;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1482_Minimum_Number_of_Days_to_Make_m_Bouquets _tcSol = new Solution1482_Minimum_Number_of_Days_to_Make_m_Bouquets();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "bloomDay = [1,10,3,10,2], m = 3, k = 1");
        try {
            int[] bloomDay = new int[]{1, 10, 3, 10, 2};
            int m = 3;
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDays(bloomDay, m, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "bloomDay = [1,10,3,10,2], m = 3, k = 2");
        try {
            int[] bloomDay = new int[]{1, 10, 3, 10, 2};
            int m = 3;
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDays(bloomDay, m, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "bloomDay = [7,7,7,7,12,7,7], m = 2, k = 3");
        try {
            int[] bloomDay = new int[]{7, 7, 7, 7, 12, 7, 7};
            int m = 2;
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minDays(bloomDay, m, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "12");
        System.out.println();
    }
}
