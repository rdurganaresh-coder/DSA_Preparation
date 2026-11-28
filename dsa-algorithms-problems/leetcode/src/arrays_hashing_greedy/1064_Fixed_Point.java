package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1064_Fixed_Point {
    public int fixedPoint(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (arr[mid] >= mid) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return arr[left] == left ? left : -1;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1064_Fixed_Point _tcSol = new Solution1064_Fixed_Point();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [-10,-5,0,3,7]");
        try {
            int[] arr = new int[]{-10, -5, 0, 3, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.fixedPoint(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [0,2,5,8,17]");
        try {
            int[] arr = new int[]{0, 2, 5, 8, 17};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.fixedPoint(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "arr = [-10,-5,3,4,7,9]");
        try {
            int[] arr = new int[]{-10, -5, 3, 4, 7, 9};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.fixedPoint(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}