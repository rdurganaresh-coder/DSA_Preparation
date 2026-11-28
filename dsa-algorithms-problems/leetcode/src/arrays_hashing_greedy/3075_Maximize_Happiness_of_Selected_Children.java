package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3075_Maximize_Happiness_of_Selected_Children {
    public long maximumHappinessSum(int[] happiness, int k) {
        Arrays.sort(happiness);
        long ans = 0;
        for (int i = 0, n = happiness.length; i < k; ++i) {
            int x = happiness[n - i - 1] - i;
            ans += Math.max(x, 0);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3075_Maximize_Happiness_of_Selected_Children _tcSol = new Solution3075_Maximize_Happiness_of_Selected_Children();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "happiness = [1,2,3], k = 2");
        try {
            int[] happiness = new int[]{1, 2, 3};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumHappinessSum(happiness, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "happiness = [1,1,1,1], k = 2");
        try {
            int[] happiness = new int[]{1, 1, 1, 1};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumHappinessSum(happiness, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "happiness = [2,3,4,5], k = 1");
        try {
            int[] happiness = new int[]{2, 3, 4, 5};
            int k = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumHappinessSum(happiness, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
}