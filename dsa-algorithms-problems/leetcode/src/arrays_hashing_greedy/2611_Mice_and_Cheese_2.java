package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2611_Mice_and_Cheese_2 {
    public int miceAndCheese(int[] reward1, int[] reward2, int k) {
        int ans = 0;
        int n = reward1.length;
        for (int i = 0; i < n; ++i) {
            ans += reward2[i];
            reward1[i] -= reward2[i];
        }
        Arrays.sort(reward1);
        for (int i = 0; i < k; ++i) {
            ans += reward1[n - i - 1];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2611_Mice_and_Cheese_2 _tcSol = new Solution2611_Mice_and_Cheese_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "reward1 = [1,1,3,4], reward2 = [4,4,1,1], k = 2");
        try {
            int[] reward1 = new int[]{1, 1, 3, 4};
            int[] reward2 = new int[]{4, 4, 1, 1};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.miceAndCheese(reward1, reward2, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "15");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "reward1 = [1,1], reward2 = [1,1], k = 2");
        try {
            int[] reward1 = new int[]{1, 1};
            int[] reward2 = new int[]{1, 1};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.miceAndCheese(reward1, reward2, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}