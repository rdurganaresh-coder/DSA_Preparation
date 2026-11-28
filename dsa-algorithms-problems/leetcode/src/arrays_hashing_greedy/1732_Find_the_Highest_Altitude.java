package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1732_Find_the_Highest_Altitude {
    public int largestAltitude(int[] gain) {
        int ans = 0, h = 0;
        for (int v : gain) {
            h += v;
            ans = Math.max(ans, h);
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1732_Find_the_Highest_Altitude _tcSol = new Solution1732_Find_the_Highest_Altitude();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "gain = [-5,1,5,0,-7]");
        try {
            int[] gain = new int[]{-5, 1, 5, 0, -7};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestAltitude(gain)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "gain = [-4,-3,-2,-1,4,3,2]");
        try {
            int[] gain = new int[]{-4, -3, -2, -1, 4, 3, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.largestAltitude(gain)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}