package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3259_Maximum_Energy_Boost_From_Two_Drinks_2 {
    public long maxEnergyBoost(int[] energyDrinkA, int[] energyDrinkB) {
        int n = energyDrinkA.length;
        long f = energyDrinkA[0], g = energyDrinkB[0];
        for (int i = 1; i < n; ++i) {
            long ff = Math.max(f + energyDrinkA[i], g);
            g = Math.max(g + energyDrinkB[i], f);
            f = ff;
        }
        return Math.max(f, g);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3259_Maximum_Energy_Boost_From_Two_Drinks_2 _tcSol = new Solution3259_Maximum_Energy_Boost_From_Two_Drinks_2();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "energyDrinkA = [1,3,1], energyDrinkB = [3,1,1]");
        try {
            int[] energyDrinkA = new int[]{1, 3, 1};
            int[] energyDrinkB = new int[]{3, 1, 1};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxEnergyBoost(energyDrinkA, energyDrinkB)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "energyDrinkA = [4,1,1], energyDrinkB = [1,1,3]");
        try {
            int[] energyDrinkA = new int[]{4, 1, 1};
            int[] energyDrinkB = new int[]{1, 1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maxEnergyBoost(energyDrinkA, energyDrinkB)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "7");
        System.out.println();
    }
}
