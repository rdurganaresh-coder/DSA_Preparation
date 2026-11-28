package arrays_hashing_greedy;


import java.util.List;
import java.util.Map;


import util.LeetCodeUtils;

import java.util.*;



class Solution1742_Maximum_Number_of_Balls_in_a_Box {
    public int countBalls(int lowLimit, int highLimit) {
        int[] cnt = new int[50];
        for (int i = lowLimit; i <= highLimit; ++i) {
            int y = 0;
            for (int x = i; x > 0; x /= 10) {
                y += x % 10;
            }
            ++cnt[y];
        }
        return Arrays.stream(cnt).max().getAsInt();
    }

    // ===== Generated test cases (from the problem examples) =====
    public static void main(String[] args) {
        Solution1742_Maximum_Number_of_Balls_in_a_Box _tcSol = new Solution1742_Maximum_Number_of_Balls_in_a_Box();
        System.out.println("Test 1");
        System.out.println("  Input   : " + "lowLimit = 1, highLimit = 10");
        try {
            int lowLimit = 1;
            int highLimit = 10;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countBalls(lowLimit, highLimit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 2");
        System.out.println("  Input   : " + "lowLimit = 5, highLimit = 15");
        try {
            int lowLimit = 5;
            int highLimit = 15;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countBalls(lowLimit, highLimit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();

        System.out.println("Test 3");
        System.out.println("  Input   : " + "lowLimit = 19, highLimit = 28");
        try {
            int lowLimit = 19;
            int highLimit = 28;
            System.out.println("  Output  : " + LeetCodeUtils.show(_tcSol.countBalls(lowLimit, highLimit)));
        } catch (Throwable e) {
            System.out.println("  Output  : ERROR " + e);
        }
        System.out.println("  Expected: " + "2");
        System.out.println();
    }
}