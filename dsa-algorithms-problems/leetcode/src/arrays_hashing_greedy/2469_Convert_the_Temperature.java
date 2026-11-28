package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2469_Convert_the_Temperature {
    public double[] convertTemperature(double celsius) {
        return new double[] {celsius + 273.15, celsius * 1.8 + 32};
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2469_Convert_the_Temperature _tcSol = new Solution2469_Convert_the_Temperature();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "celsius = 36.50");
        try {
            double celsius = 36.5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convertTemperature(celsius)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[309.65000,97.70000]");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "celsius = 122.11");
        try {
            double celsius = 122.11;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.convertTemperature(celsius)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "[395.26000,251.79800]");
        System.out.println();
    }
}