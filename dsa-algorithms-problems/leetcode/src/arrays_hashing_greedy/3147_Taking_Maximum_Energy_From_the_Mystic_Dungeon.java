package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3147_Taking_Maximum_Energy_From_the_Mystic_Dungeon {
    public int maximumEnergy(int[] energy, int k) {
        int ans = -(1 << 30);
        int n = energy.length;
        for (int i = n - k; i < n; ++i) {
            for (int j = i, s = 0; j >= 0; j -= k) {
                s += energy[j];
                ans = Math.max(ans, s);
            }
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3147_Taking_Maximum_Energy_From_the_Mystic_Dungeon _tcSol = new Solution3147_Taking_Maximum_Energy_From_the_Mystic_Dungeon();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "energy = [5,2,-10,-5,1], k = 3");
        try {
            int[] energy = new int[]{5, 2, -10, -5, 1};
            int k = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumEnergy(energy, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "energy = [-2,-3,-1], k = 2");
        try {
            int[] energy = new int[]{-2, -3, -1};
            int k = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumEnergy(energy, k)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}