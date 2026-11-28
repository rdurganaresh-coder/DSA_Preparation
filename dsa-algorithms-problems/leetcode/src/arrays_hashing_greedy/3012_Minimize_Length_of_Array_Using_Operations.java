package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3012_Minimize_Length_of_Array_Using_Operations {
    public int minimumArrayLength(int[] nums) {
        int mi = Arrays.stream(nums).min().getAsInt();
        int cnt = 0;
        for (int x : nums) {
            if (x % mi != 0) {
                return 1;
            }
            if (x == mi) {
                ++cnt;
            }
        }
        return (cnt + 1) / 2;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3012_Minimize_Length_of_Array_Using_Operations _tcSol = new Solution3012_Minimize_Length_of_Array_Using_Operations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "nums = [1,4,3,1]");
        try {
            int[] nums = new int[]{1, 4, 3, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumArrayLength(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "nums = [5,5,5,10,5]");
        try {
            int[] nums = new int[]{5, 5, 5, 10, 5};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumArrayLength(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "nums = [2,3,4]");
        try {
            int[] nums = new int[]{2, 3, 4};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumArrayLength(nums)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();
    }
}