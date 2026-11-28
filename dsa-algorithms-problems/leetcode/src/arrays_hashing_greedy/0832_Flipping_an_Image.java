package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0832_Flipping_an_Image {
    public int[][] flipAndInvertImage(int[][] image) {
        for (var row : image) {
            int i = 0, j = row.length - 1;
            for (; i < j; ++i, --j) {
                if (row[i] == row[j]) {
                    row[i] ^= 1;
                    row[j] ^= 1;
                }
            }
            if (i == j) {
                row[i] ^= 1;
            }
        }
        return image;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0832_Flipping_an_Image _tcSol = new Solution0832_Flipping_an_Image();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "image = [[1,1,0],[1,0,1],[0,0,0]]");
        try {
            int[][] image = new int[][]{new int[]{1, 1, 0}, new int[]{1, 0, 1}, new int[]{0, 0, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.flipAndInvertImage(image)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,0,0],[0,1,0],[1,1,1]]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "image = [[1,1,0,0],[1,0,0,1],[0,1,1,1],[1,0,1,0]]");
        try {
            int[][] image = new int[][]{new int[]{1, 1, 0, 0}, new int[]{1, 0, 0, 1}, new int[]{0, 1, 1, 1}, new int[]{1, 0, 1, 0}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.flipAndInvertImage(image)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]");
        System.out.println();
    }
}