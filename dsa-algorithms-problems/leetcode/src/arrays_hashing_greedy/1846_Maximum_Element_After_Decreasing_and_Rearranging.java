package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1846_Maximum_Element_After_Decreasing_and_Rearranging {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        int n = arr.length;
        Arrays.sort(arr);
        arr[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; ++i) {
            arr[i] = Math.min(arr[i], arr[i - 1] + 1);
        }
        return arr[n - 1];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1846_Maximum_Element_After_Decreasing_and_Rearranging _tcSol = new Solution1846_Maximum_Element_After_Decreasing_and_Rearranging();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arr = [2,2,1,2,1]");
        try {
            int[] arr = new int[]{2, 2, 1, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumElementAfterDecrementingAndRearranging(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arr = [100,1,1000]");
        try {
            int[] arr = new int[]{100, 1, 1000};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumElementAfterDecrementingAndRearranging(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "arr = [1,2,3,4,5]");
        try {
            int[] arr = new int[]{1, 2, 3, 4, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumElementAfterDecrementingAndRearranging(arr)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}