package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution0134_Gas_Station {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int i = n - 1, j = n - 1;
        int cnt = 0, s = 0;
        while (cnt < n) {
            s += gas[j] - cost[j];
            ++cnt;
            j = (j + 1) % n;
            while (s < 0 && cnt < n) {
                --i;
                s += gas[i] - cost[i];
                ++cnt;
            }
        }
        return s < 0 ? -1 : i;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution0134_Gas_Station _tcSol = new Solution0134_Gas_Station();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "gas = [1,2,3,4,5], cost = [3,4,5,1,2]");
        try {
            int[] gas = new int[]{1, 2, 3, 4, 5};
            int[] cost = new int[]{3, 4, 5, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canCompleteCircuit(gas, cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "gas = [2,3,4], cost = [3,4,3]");
        try {
            int[] gas = new int[]{2, 3, 4};
            int[] cost = new int[]{3, 4, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.canCompleteCircuit(gas, cost)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "-1");
        System.out.println();
    }
}