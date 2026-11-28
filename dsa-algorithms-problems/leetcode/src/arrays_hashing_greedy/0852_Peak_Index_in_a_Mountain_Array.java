package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0852_Peak_Index_in_a_Mountain_Array {
    public int peakIndexInMountainArray(int[] arr) {
        int left = 1, right = arr.length - 2;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (arr[mid] > arr[mid + 1]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0852_Peak_Index_in_a_Mountain_Array _tcSol = new Solution0852_Peak_Index_in_a_Mountain_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [0,1,0]");
        try {
            int[] arr = new int[]{0, 1, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.peakIndexInMountainArray(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [0,2,1,0]");
        try {
            int[] arr = new int[]{0, 2, 1, 0};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.peakIndexInMountainArray(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "arr = [0,10,5,2]");
        try {
            int[] arr = new int[]{0, 10, 5, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.peakIndexInMountainArray(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}