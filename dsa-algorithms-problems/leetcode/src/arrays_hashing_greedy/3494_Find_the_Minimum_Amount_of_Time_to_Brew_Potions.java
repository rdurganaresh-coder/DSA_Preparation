package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3494_Find_the_Minimum_Amount_of_Time_to_Brew_Potions {
    public long minTime(int[] skill, int[] mana) {
        int n = skill.length;
        long[] f = new long[n];
        for (int x : mana) {
            long tot = 0;
            for (int i = 0; i < n; ++i) {
                tot = Math.max(tot, f[i]) + skill[i] * x;
            }
            f[n - 1] = tot;
            for (int i = n - 2; i >= 0; --i) {
                f[i] = f[i + 1] - skill[i + 1] * x;
            }
        }
        return f[n - 1];
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3494_Find_the_Minimum_Amount_of_Time_to_Brew_Potions _tcSol = new Solution3494_Find_the_Minimum_Amount_of_Time_to_Brew_Potions();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "skill = [1,5,2,4], mana = [5,1,4,2]");
        try {
            int[] skill = new int[]{1, 5, 2, 4};
            int[] mana = new int[]{5, 1, 4, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minTime(skill, mana)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "110");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "skill = [1,1,1], mana = [1,1,1]");
        try {
            int[] skill = new int[]{1, 1, 1};
            int[] mana = new int[]{1, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minTime(skill, mana)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "skill = [1,2,3,4], mana = [1,2]");
        try {
            int[] skill = new int[]{1, 2, 3, 4};
            int[] mana = new int[]{1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.minTime(skill, mana)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "21");
        System.out.println();
    }
}
