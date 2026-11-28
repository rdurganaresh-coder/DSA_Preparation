package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution3207_Maximum_Points_After_Enemy_Battles {
    public long maximumPoints(int[] enemyEnergies, int currentEnergy) {
        Arrays.sort(enemyEnergies);
        if (currentEnergy < enemyEnergies[0]) {
            return 0;
        }
        long ans = 0;
        for (int i = enemyEnergies.length - 1; i >= 0; --i) {
            ans += currentEnergy / enemyEnergies[0];
            currentEnergy %= enemyEnergies[0];
            currentEnergy += enemyEnergies[i];
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution3207_Maximum_Points_After_Enemy_Battles _tcSol = new Solution3207_Maximum_Points_After_Enemy_Battles();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "enemyEnergies = [3,2,2], currentEnergy = 2");
        try {
            int[] enemyEnergies = new int[]{3, 2, 2};
            int currentEnergy = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumPoints(enemyEnergies, currentEnergy)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "enemyEnergies = [2], currentEnergy = 10");
        try {
            int[] enemyEnergies = new int[]{2};
            int currentEnergy = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.maximumPoints(enemyEnergies, currentEnergy)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "5");
        System.out.println();
    }
};