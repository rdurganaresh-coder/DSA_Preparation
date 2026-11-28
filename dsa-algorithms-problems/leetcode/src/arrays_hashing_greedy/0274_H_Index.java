package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;


import util.LeetCodeUtils;

import java.util.Arrays;

class Solution0274_H_Index {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int n = citations.length;
        for (int h = n; h > 0; --h) {
            if (citations[n - h] >= h) {
                return h;
            }
        }
        return 0;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0274_H_Index _tcSol = new Solution0274_H_Index();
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