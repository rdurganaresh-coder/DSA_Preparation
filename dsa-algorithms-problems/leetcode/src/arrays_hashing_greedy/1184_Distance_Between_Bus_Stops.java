package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1184_Distance_Between_Bus_Stops {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        int s = Arrays.stream(distance).sum();
        int n = distance.length, t = 0;
        while (start != destination) {
            t += distance[start];
            start = (start + 1) % n;
        }
        return Math.min(t, s - t);
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1184_Distance_Between_Bus_Stops _tcSol = new Solution1184_Distance_Between_Bus_Stops();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "distance = [1,2,3,4], start = 0, destination = 1");
        try {
            int[] distance = new int[]{1, 2, 3, 4};
            int start = 0;
            int destination = 1;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distanceBetweenBusStops(distance, start, destination)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "1");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "distance = [1,2,3,4], start = 0, destination = 2");
        try {
            int[] distance = new int[]{1, 2, 3, 4};
            int start = 0;
            int destination = 2;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distanceBetweenBusStops(distance, start, destination)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "3");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "distance = [1,2,3,4], start = 0, destination = 3");
        try {
            int[] distance = new int[]{1, 2, 3, 4};
            int start = 0;
            int destination = 3;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.distanceBetweenBusStops(distance, start, destination)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "4");
        System.out.println();
    }
}
