package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1198_Find_Smallest_Common_Element_in_All_Rows {
    public int smallestCommonElement(int[][] mat) {
        int[] cnt = new int[10001];
        for (var row : mat) {
            for (int x : row) {
                if (++cnt[x] == mat.length) {
                    return x;
                }
            }
        }
        return -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1198_Find_Smallest_Common_Element_in_All_Rows _tcSol = new Solution1198_Find_Smallest_Common_Element_in_All_Rows();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "mat = [[1,2,3,4,5],[2,4,5,8,10],[3,5,7,9,11],[1,3,5,7,9]]");
        try {
            int[][] mat = new int[][]{new int[]{1, 2, 3, 4, 5}, new int[]{2, 4, 5, 8, 10}, new int[]{3, 5, 7, 9, 11}, new int[]{1, 3, 5, 7, 9}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestCommonElement(mat)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "mat = [[1,2,3],[2,3,4],[2,3,5]]");
        try {
            int[][] mat = new int[][]{new int[]{1, 2, 3}, new int[]{2, 3, 4}, new int[]{2, 3, 5}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.smallestCommonElement(mat)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}