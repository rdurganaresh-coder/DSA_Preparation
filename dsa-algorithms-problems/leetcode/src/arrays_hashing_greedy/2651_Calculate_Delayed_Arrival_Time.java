package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution2651_Calculate_Delayed_Arrival_Time {
    public int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
        return (arrivalTime + delayedTime) % 24;
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution2651_Calculate_Delayed_Arrival_Time _tcSol = new Solution2651_Calculate_Delayed_Arrival_Time();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "arrivalTime = 15, delayedTime = 5");
        try {
            int arrivalTime = 15;
            int delayedTime = 5;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findDelayedArrivalTime(arrivalTime, delayedTime)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "20");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "arrivalTime = 13, delayedTime = 11");
        try {
            int arrivalTime = 13;
            int delayedTime = 11;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.findDelayedArrivalTime(arrivalTime, delayedTime)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "0");
        System.out.println();
    }
}