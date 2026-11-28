package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1287_Element_Appearing_More_Than_25_In_Sorted_Array {
    public int findSpecialInteger(int[] arr) {
        for (int i = 0;; ++i) {
            if (arr[i] == (arr[i + (arr.length >> 2)])) {
                return arr[i];
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1287_Element_Appearing_More_Than_25_In_Sorted_Array _tcSol = new Solution1287_Element_Appearing_More_Than_25_In_Sorted_Array();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [1,2,2,6,6,6,6,7,10]");
        try {
            int[] arr = new int[]{1, 2, 2, 6, 6, 6, 6, 7, 10};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSpecialInteger(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "6");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [1,1]");
        try {
            int[] arr = new int[]{1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findSpecialInteger(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}
