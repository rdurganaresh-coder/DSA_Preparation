package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3301_Maximize_the_Total_Height_of_Unique_Towers {
    public long maximumTotalSum(int[] maximumHeight) {
        long ans = 0;
        int mx = 1 << 30;
        Arrays.sort(maximumHeight);
        for (int i = maximumHeight.length - 1; i >= 0; --i) {
            int x = Math.min(maximumHeight[i], mx - 1);
            if (x <= 0) {
                return -1;
            }
            ans += x;
            mx = x;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3301_Maximize_the_Total_Height_of_Unique_Towers _tcSol = new Solution3301_Maximize_the_Total_Height_of_Unique_Towers();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "maximumHeight = [2,3,4,3]");
        try {
            int[] maximumHeight = new int[]{2, 3, 4, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumTotalSum(maximumHeight)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "10");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "maximumHeight = [15,10]");
        try {
            int[] maximumHeight = new int[]{15, 10};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumTotalSum(maximumHeight)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "25");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "maximumHeight = [2,2,1]");
        try {
            int[] maximumHeight = new int[]{2, 2, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumTotalSum(maximumHeight)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}
