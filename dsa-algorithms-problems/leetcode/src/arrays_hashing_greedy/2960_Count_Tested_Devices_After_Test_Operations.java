package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2960_Count_Tested_Devices_After_Test_Operations {
    public int countTestedDevices(int[] batteryPercentages) {
        int ans = 0;
        for (int x : batteryPercentages) {
            ans += x > ans ? 1 : 0;
        }
        return ans;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2960_Count_Tested_Devices_After_Test_Operations _tcSol = new Solution2960_Count_Tested_Devices_After_Test_Operations();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "batteryPercentages = [1,1,2,1,3]");
        try {
            int[] batteryPercentages = new int[]{1, 1, 2, 1, 3};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countTestedDevices(batteryPercentages)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "batteryPercentages = [0,1,2]");
        try {
            int[] batteryPercentages = new int[]{0, 1, 2};
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countTestedDevices(batteryPercentages)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}