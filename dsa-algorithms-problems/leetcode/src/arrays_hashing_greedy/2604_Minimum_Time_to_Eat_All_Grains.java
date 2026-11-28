package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2604_Minimum_Time_to_Eat_All_Grains {
    private int[] hens;
    private int[] grains;
    private int m;

    public int minimumTime(int[] hens, int[] grains) {
        m = grains.length;
        this.hens = hens;
        this.grains = grains;
        Arrays.sort(hens);
        Arrays.sort(grains);
        int l = 0;
        int r = Math.abs(hens[0] - grains[0]) + grains[m - 1] - grains[0];
        while (l < r) {
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    private boolean check(int t) {
        int j = 0;
        for (int x : hens) {
            if (j == m) {
                return true;
            }
            int y = grains[j];
            if (y <= x) {
                int d = x - y;
                if (d > t) {
                    return false;
                }
                while (j < m && grains[j] <= x) {
                    ++j;
                }
                while (j < m && Math.min(d, grains[j] - x) + grains[j] - y <= t) {
                    ++j;
                }
            } else {
                while (j < m && grains[j] - x <= t) {
                    ++j;
                }
            }
        }
        return j == m;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2604_Minimum_Time_to_Eat_All_Grains _tcSol = new Solution2604_Minimum_Time_to_Eat_All_Grains();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "hens = [3,6,7], grains = [2,4,7,9]");
        try {
            int[] hens = new int[]{3, 6, 7};
            int[] grains = new int[]{2, 4, 7, 9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumTime(hens, grains)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "hens = [4,6,109,111,213,215], grains = [5,110,214]");
        try {
            int[] hens = new int[]{4, 6, 109, 111, 213, 215};
            int[] grains = new int[]{5, 110, 214};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumTime(hens, grains)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}