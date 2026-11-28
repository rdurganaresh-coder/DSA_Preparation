package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1691_Maximum_Height_by_Stacking_Cuboids {
    public int maxHeight(int[][] cuboids) {
        for (var c : cuboids) {
            Arrays.sort(c);
        }
        Arrays.sort(cuboids,
            (a, b) -> a[0] == b[0] ? (a[1] == b[1] ? a[2] - b[2] : a[1] - b[1]) : a[0] - b[0]);
        int n = cuboids.length;
        int[] f = new int[n];
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (cuboids[j][1] <= cuboids[i][1] && cuboids[j][2] <= cuboids[i][2]) {
                    f[i] = Math.max(f[i], f[j]);
                }
            }
            f[i] += cuboids[i][2];
        }
        return Arrays.stream(f).max().getAsInt();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1691_Maximum_Height_by_Stacking_Cuboids _tcSol = new Solution1691_Maximum_Height_by_Stacking_Cuboids();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "cuboids = [[50,45,20],[95,37,53],[45,23,12]]");
        try {
            int[][] cuboids = new int[][]{new int[]{50, 45, 20}, new int[]{95, 37, 53}, new int[]{45, 23, 12}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxHeight(cuboids)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "190");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "cuboids = [[38,25,45],[76,35,3]]");
        try {
            int[][] cuboids = new int[][]{new int[]{38, 25, 45}, new int[]{76, 35, 3}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxHeight(cuboids)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "76");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "cuboids = [[7,11,17],[7,17,11],[11,7,17],[11,17,7],[17,7,11],[17,11,7]]");
        try {
            int[][] cuboids = new int[][]{new int[]{7, 11, 17}, new int[]{7, 17, 11}, new int[]{11, 7, 17}, new int[]{11, 17, 7}, new int[]{17, 7, 11}, new int[]{17, 11, 7}};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxHeight(cuboids)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "102");
        System.out.println();
    }
}