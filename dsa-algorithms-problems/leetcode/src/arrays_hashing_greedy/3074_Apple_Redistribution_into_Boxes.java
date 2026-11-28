package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3074_Apple_Redistribution_into_Boxes {
    public int minimumBoxes(int[] apple, int[] capacity) {
        Arrays.sort(capacity);
        int s = 0;
        for (int x : apple) {
            s += x;
        }
        for (int i = 1, n = capacity.length;; ++i) {
            s -= capacity[n - i];
            if (s <= 0) {
                return i;
            }
        }
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3074_Apple_Redistribution_into_Boxes _tcSol = new Solution3074_Apple_Redistribution_into_Boxes();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "apple = [1,3,2], capacity = [4,3,1,5,2]");
        try {
            int[] apple = new int[]{1, 3, 2};
            int[] capacity = new int[]{4, 3, 1, 5, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumBoxes(apple, capacity)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "apple = [5,5,5], capacity = [2,4,2,7]");
        try {
            int[] apple = new int[]{5, 5, 5};
            int[] capacity = new int[]{2, 4, 2, 7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minimumBoxes(apple, capacity)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}