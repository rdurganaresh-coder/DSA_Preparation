package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2554_Maximum_Number_of_Integers_to_Choose_From_a_Range_I {
    public int maxCount(int[] banned, int n, int maxSum) {
        Set<Integer> ban = new HashSet<>(banned.length);
        for (int x : banned) {
            ban.add(x);
        }
        int ans = 0, s = 0;
        for (int i = 1; i <= n && s + i <= maxSum; ++i) {
            if (!ban.contains(i)) {
                ++ans;
                s += i;
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2554_Maximum_Number_of_Integers_to_Choose_From_a_Range_I _tcSol = new Solution2554_Maximum_Number_of_Integers_to_Choose_From_a_Range_I();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "banned = [1,6,5], n = 5, maxSum = 6");
        try {
            int[] banned = new int[]{1, 6, 5};
            int n = 5;
            int maxSum = 6;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxCount(banned, n, maxSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "banned = [1,2,3,4,5,6,7], n = 8, maxSum = 1");
        try {
            int[] banned = new int[]{1, 2, 3, 4, 5, 6, 7};
            int n = 8;
            int maxSum = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxCount(banned, n, maxSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "banned = [11], n = 7, maxSum = 50");
        try {
            int[] banned = new int[]{11};
            int n = 7;
            int maxSum = 50;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxCount(banned, n, maxSum)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}