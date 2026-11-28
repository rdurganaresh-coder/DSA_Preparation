package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

class Solution0274_H_Index_2 {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] cnt = new int[n + 1];
        for (int x : citations) {
            ++cnt[Math.min(x, n)];
        }
        for (int h = n, s = 0;; --h) {
            s += cnt[h];
            if (s >= h) {
                return h;
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0274_H_Index_2 _tcSol = new Solution0274_H_Index_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "citations = [3,0,6,1,5]");
        try {
            int[] citations = new int[]{3, 0, 6, 1, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hIndex(citations)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "citations = [1,3,1]");
        try {
            int[] citations = new int[]{1, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.hIndex(citations)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}